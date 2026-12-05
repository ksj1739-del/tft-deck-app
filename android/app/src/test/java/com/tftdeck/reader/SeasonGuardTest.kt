package com.tftdeck.reader

import androidx.compose.ui.graphics.luminance
import com.tftdeck.reader.data.ChampionRow
import com.tftdeck.reader.data.ChampionsFile
import com.tftdeck.reader.data.FeedJson
import com.tftdeck.reader.data.FeedVersion
import com.tftdeck.reader.data.StatsParser
import com.tftdeck.reader.data.SyncResult
import com.tftdeck.reader.overlay.COST_TINT_UNKNOWN
import com.tftdeck.reader.overlay.costTint
import com.tftdeck.reader.ui.COST_COLOR_UNKNOWN
import com.tftdeck.reader.ui.ListBanner
import com.tftdeck.reader.ui.codex.CodexQuery
import com.tftdeck.reader.ui.costColor
import com.tftdeck.reader.ui.listBannerFor
import com.tftdeck.reader.ui.refreshMessage
import com.tftdeck.reader.ui.screens.listBannerText
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.time.Instant

/**
 * 다음 세트·수집 봇 고장에 대비한 안전망(1.3.3): 데이터가 묵으면 뜨는 배너, 동봉 데이터의 코스트가 모두 색을 갖는지,
 * 도감 코스트 칩이 데이터에서 나오는지.
 */
class SeasonGuardTest {

    private val now = Instant.parse("2026-12-05T12:00:00Z").toEpochMilli()
    private val hour = 60L * 60 * 1000

    private fun madeHoursAgo(hours: Long) =
        FeedVersion(schemaVersion = 2, generatedAt = Instant.ofEpochMilli(now - hours * hour).toString())

    private fun banner(
        version: FeedVersion,
        lastSyncedHoursAgo: Long? = 1,
        syncing: Boolean = false,
        error: String? = null,
        fromBundle: Boolean = false,
    ): ListBanner? = listBannerFor(
        fromBundle = fromBundle,
        syncing = syncing,
        lastError = error,
        lastSyncedAt = lastSyncedHoursAgo?.let { now - it * hour },
        version = version,
        now = now,
    )

    // -- 묵은 데이터 배너 -------------------------------------------------------

    @Test
    fun `확인은 제때 했는데 데이터가 3일 넘게 묵으면 수집 지연 배너`() {
        val shown = banner(madeHoursAgo(5 * 24 + 3))
        assertEquals(ListBanner.SourceStale(123), shown)
        assertEquals("5일 전 데이터 · 수집 지연" to "새로고침", listBannerText(shown!!))
    }

    @Test
    fun `72시간까지는 정상이라 배너가 없다`() {
        assertNull(banner(madeHoursAgo(20)))
        assertNull(banner(madeHoursAgo(71)))
        assertNull(banner(madeHoursAgo(72)))
    }

    @Test
    fun `생성 시각을 모르면 묵었다고 하지 않는다`() {
        assertNull(banner(FeedVersion(schemaVersion = 2, generatedAt = "")))
        assertNull(banner(FeedVersion(schemaVersion = 2, generatedAt = "어제")))
        // 기기 시계보다 미래(시계가 틀린 기기)
        assertNull(banner(FeedVersion(schemaVersion = 2, generatedAt = "2026-12-09T00:00:00Z")))
    }

    @Test
    fun `받는 중·실패·동봉·오래 확인 못 함이 먼저 뜬다`() {
        val old = madeHoursAgo(10 * 24)
        assertEquals(ListBanner.Syncing, banner(old, syncing = true))
        assertEquals(ListBanner.Failed("네트워크 오류"), banner(old, error = "네트워크 오류"))
        assertEquals(
            ListBanner.Bundled("19.1"),
            banner(old.copy(patchGlobal = "19.1"), lastSyncedHoursAgo = null, fromBundle = true),
        )
        assertEquals(ListBanner.Stale(240), banner(old, lastSyncedHoursAgo = 48))
        // 이번에 확인한 적이 없으면(동봉도 아님) 서버 탓이라고 하지 않는다
        assertNull(banner(old, lastSyncedHoursAgo = null))
    }

    @Test
    fun `새로고침 뒤에도 데이터가 묵었으면 서버에 새 데이터가 없다고 답한다`() {
        val stale = madeHoursAgo(4 * 24).copy(patchGlobal = "19.1")
        val fresh = madeHoursAgo(10).copy(patchGlobal = "19.1")
        val updated = SyncResult.Updated(patch = "16.24", deckCount = 69)
        // 강제 갱신은 같은 내용도 다시 받아 Updated 가 된다 — 묵은 데이터면 '새로고침했습니다'라고 하지 않는다
        assertEquals("서버에도 아직 새 데이터가 없습니다", refreshMessage(updated, stale, now))
        assertEquals("서버에도 아직 새 데이터가 없습니다", refreshMessage(SyncResult.UpToDate, stale, now))
        assertEquals("덱 데이터를 새로고침했습니다 (패치 19.1)", refreshMessage(updated, fresh, now))
        assertEquals("이미 최신 데이터입니다", refreshMessage(SyncResult.UpToDate, fresh, now))
        assertEquals("이미 최신 데이터입니다", refreshMessage(SyncResult.UpToDate, null, now))
        // 실패는 데이터 나이와 상관없이 실패 사유를 먼저 말한다
        assertEquals("새로고침하지 못했습니다 · 네트워크 오류", refreshMessage(SyncResult.Failed("네트워크 오류"), stale, now))
    }

    // -- 코스트 색 -------------------------------------------------------------

    @Test
    fun `동봉 데이터의 모든 코스트가 앱과 오버레이 양쪽에 색이 있다`() {
        // 다음 세트 데이터를 앱에 담을 때 새 코스트가 생기면 여기서 걸린다 — costColor·costTint 에 같이 넣는다.
        val champions = StatsParser.parseChampions(File("src/main/assets/stats/champions.json").readText())
            ?: error("champions.json 파싱 실패")
        val feed = FeedJson.decodeFeed(File("src/main/assets/decks.json").readText())
        val costs = (champions.champions.mapNotNull { it.cost } + feed.decks.flatMap { deck -> deck.units.mapNotNull { it.cost } })
            .filter { it > 0 }
            .toSortedSet()
        assertTrue("동봉 데이터에서 코스트를 하나도 읽지 못했다", costs.isNotEmpty())
        costs.forEach { cost ->
            assertNotEquals("앱 ${cost}코스트 색", COST_COLOR_UNKNOWN, costColor(cost))
            assertNotEquals("오버레이 ${cost}코스트 색", COST_TINT_UNKNOWN, costTint(cost))
        }
    }

    @Test
    fun `7코스트 연보라는 4코스트 보라보다 밝아 작은 테두리에서도 갈린다`() {
        assertTrue(costColor(7).luminance() > costColor(4).luminance() + 0.1f)
        assertTrue(costTint(7).luminance() > costTint(4).luminance() + 0.1f)
    }

    @Test
    fun `도감 코스트 칩은 데이터에 있는 코스트만 오름차순으로`() {
        // 세트에 매이지 않게 만든 표: 다음 세트에 6·8코스트가 생겨도 칩이 따라오고, 0(소환물)·모르는 값은 뺀다
        val file = ChampionsFile(
            champions = listOf(7, 1, 3, 1, 0, null, 8, 5).mapIndexed { i, cost -> ChampionRow(id = "c$i", cost = cost) },
        )
        assertEquals(listOf(1, 3, 5, 7, 8), CodexQuery.championCostOptions(file))
        assertEquals(emptyList<Int>(), CodexQuery.championCostOptions(ChampionsFile()))
    }
}
