package com.tftdeck.reader

import com.tftdeck.reader.data.BucketMeta
import com.tftdeck.reader.data.Catalog
import com.tftdeck.reader.data.CatalogEntry
import com.tftdeck.reader.data.CatalogIndex
import com.tftdeck.reader.data.ChampionMark
import com.tftdeck.reader.data.ChampionUnlock
import com.tftdeck.reader.data.HeroAugmentRef
import com.tftdeck.reader.data.championMarks
import com.tftdeck.reader.data.Deck
import com.tftdeck.reader.data.DeckFeed
import com.tftdeck.reader.data.DeckKeys
import com.tftdeck.reader.data.FeedJson
import com.tftdeck.reader.data.MetaBucketInfo
import com.tftdeck.reader.data.Unit
import com.tftdeck.reader.overlay.overlayUnlockLines
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** 세트 19 해금 챔피언 조건과 새 시즌 초반의 빈 구간 표시. */
class UnlockTest {

    private val rakan = ChampionUnlock(
        level = null,
        conditions = listOf("8레벨 이상일 때 전투 4회 연속 승리", "8레벨 이상일 때 전투 3회 연속 패배"),
    )

    @Test
    fun `해금 요약은 시작 레벨과 조건을 한 줄로`() {
        assertEquals("8레벨 이상일 때 전투 4회 연속 승리 / 8레벨 이상일 때 전투 3회 연속 패배", rakan.summary)
        val vayne = ChampionUnlock(level = 7, conditions = listOf("서로 다른 락 또는 재주꾼 유닛 별 레벨 총합 5"))
        assertEquals("7레벨부터 · 서로 다른 락 또는 재주꾼 유닛 별 레벨 총합 5", vayne.summary)
    }

    @Test
    fun `피드 catalog 의 unlock 을 읽고 없으면 null`() {
        val text = """
            {"catalog": {"champions": [
              {"id": "DA_Rakan19", "name": "라칸", "cost": 7,
               "unlock": {"level": null, "conditions": ["8레벨 이상일 때 전투 4회 연속 승리"]}},
              {"id": "DA_19_Ahri", "name": "아리", "cost": 4}
            ]}}
        """.trimIndent()
        val feed = FeedJson.decodeFeed(text)
        val byId = feed.catalog.champions.associateBy { it.id }
        assertEquals(listOf("8레벨 이상일 때 전투 4회 연속 승리"), byId.getValue("DA_Rakan19").unlock?.conditions)
        assertNull(byId.getValue("DA_19_Ahri").unlock)
    }

    @Test
    fun `오버레이 요약은 덱 보드의 해금 챔피언만 한 줄씩`() {
        val catalog = CatalogIndex(
            Catalog(
                champions = listOf(
                    CatalogEntry(id = "DA_Rakan19", name = "라칸", cost = 7, unlock = rakan),
                    CatalogEntry(id = "DA_19_Ahri", name = "아리", cost = 4),
                ),
            ),
        )
        val deck = Deck(
            id = "m-1",
            kind = DeckKeys.KIND_META,
            name = "보이 밴드",
            units = listOf(Unit(id = "DA_19_Ahri", name = "아리"), Unit(id = "DA_Rakan19", name = "라칸")),
        )
        assertEquals(listOf("해금 라칸 · ${rakan.summary}"), overlayUnlockLines(deck, catalog))
        assertTrue(overlayUnlockLines(deck.copy(units = listOf(Unit(id = "DA_19_Ahri", name = "아리"))), catalog).isEmpty())
    }

    @Test
    fun `얼굴 표시 지도는 해금·영웅 증강 챔피언만, 영증은 증강 그림 주소를 함께`() {
        val icon = "https://cdn.metatft.com/file/metatft/augments/t_augmenticon_annie19.png"
        val marks = championMarks(
            Catalog(
                champions = listOf(
                    CatalogEntry(id = "DA_Rakan19", name = "라칸", unlock = rakan),
                    CatalogEntry(
                        id = "DA_Annie19",
                        name = "애니",
                        heroAugments = listOf(HeroAugmentRef("DA_Annie19_HeroAugment", "티버! 무대가 안 보여", icon)),
                    ),
                    CatalogEntry(id = "DA_19_Ahri", name = "아리"),
                ),
            ),
        )
        assertEquals(ChampionMark(unlock = true, hero = false), marks["DA_Rakan19"])
        assertEquals(ChampionMark(unlock = false, hero = true, heroIcon = icon), marks["DA_Annie19"])
        assertNull(marks["DA_19_Ahri"])
    }

    @Test
    fun `판이 없는 구간은 metaGradeCuts empty 로 안다`() {
        val feed = DeckFeed(
            buckets = mapOf(
                "goldem" to BucketMeta(label = "골드~에메랄드", default = true, metaGradeCuts = MetaBucketInfo(boards = 1329737)),
                "master" to BucketMeta(label = "마스터+", metaGradeCuts = MetaBucketInfo(boards = 0, empty = true)),
                // 클러스터 행은 있어도 총 320판(문턱 1000 미만)이라 등급 받는 덱이 없다(2026-12-04 다이아+).
                "diamond" to BucketMeta(label = "다이아+", metaGradeCuts = MetaBucketInfo(boards = 320, minSample = 1000)),
                "low" to BucketMeta(label = "실버 이하", metaGradeCuts = MetaBucketInfo(boards = 2729999, minSample = 1000)),
            ),
        )
        assertTrue(feed.bucketHasNoGames("master"))
        assertTrue(feed.bucketHasNoGames("diamond"))
        assertFalse(feed.bucketHasNoGames("goldem"))
        assertFalse(feed.bucketHasNoGames("low"))
        assertFalse(feed.bucketHasNoGames("all"))
    }
}
