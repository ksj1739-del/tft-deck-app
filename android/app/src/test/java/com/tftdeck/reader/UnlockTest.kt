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
import com.tftdeck.reader.overlay.overlayUnlockDetail
import com.tftdeck.reader.overlay.overlayUnlockLine
import com.tftdeck.reader.overlay.overlayUnlocks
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
    fun `오버레이 해금 줄은 고른 레벨 구성의 해금만, 때가 정해진 해금은 구성 밖이어도 맨 앞에`() {
        val seraphine = ChampionUnlock(conditions = listOf("스테이지 2 공동 선택 전에 새로고침 4회"))
        val zac = ChampionUnlock(level = 7, conditions = listOf("서로 다른 비치 팝 또는 전쟁기계 챔피언 5명"))
        val catalog = CatalogIndex(
            Catalog(
                champions = listOf(
                    CatalogEntry(id = "DA_Rakan19", name = "라칸", cost = 7, unlock = rakan),
                    CatalogEntry(id = "DA_Zac19", name = "자크", cost = 5, unlock = zac),
                    CatalogEntry(id = "DA_Seraphine19", name = "세라핀", cost = 3, unlock = seraphine),
                    CatalogEntry(id = "DA_19_Ahri", name = "아리", cost = 4),
                ),
            ),
        )
        val deck = Deck(
            id = "m-1",
            kind = DeckKeys.KIND_META,
            name = "보이 밴드",
            units = listOf(Unit(id = "DA_19_Ahri"), Unit(id = "DA_Rakan19"), Unit(id = "DA_Zac19"), Unit(id = "DA_Seraphine19")),
        )
        // 고른 레벨 구성에 아리·자크: 자크는 들고 라칸은 뺀다. 세라핀은 구성에 없어도 때가 정해진 해금이라 맨 앞.
        val unlocks = overlayUnlocks(deck, catalog, listOf("DA_19_Ahri", "DA_Zac19"))
        assertEquals(listOf("세라핀", "자크"), unlocks.map { it.name })
        assertEquals(listOf(true, false), unlocks.map { it.timed })
        // 둘 이상이면 이름만 한 줄, 조건은 펼친 줄에.
        assertEquals("해금 세라핀·자크", overlayUnlockLine(unlocks))
        assertEquals("해금 자크 · ${zac.summary}", overlayUnlockDetail(unlocks[1]))
        // 한 명이면 조건까지 그 한 줄. 해금 챔피언이 없으면 줄이 없다.
        val one = overlayUnlocks(deck.copy(units = deck.units.dropLast(1)), catalog, listOf("DA_Rakan19"))
        assertEquals("해금 라칸 · ${rakan.summary}", overlayUnlockLine(one))
        val none = overlayUnlocks(deck.copy(units = listOf(Unit(id = "DA_19_Ahri"))), catalog, listOf("DA_19_Ahri"))
        assertTrue(none.isEmpty())
        assertNull(overlayUnlockLine(none))
    }

    @Test
    fun `동봉 데이터 - 때가 정해진 해금은 세라핀처럼 스테이지를 말하는 조건뿐이다`() {
        val feed = FeedJson.decodeFeed(java.io.File("src/main/assets/decks.json").readText())
        val catalog = CatalogIndex(feed.catalog)
        val everyone = feed.catalog.champions.map { it.id }
        val timed = overlayUnlocks(Deck(units = everyone.map { Unit(id = it) }), catalog, emptyList())
        // 고른 구성이 비어도 남는 것은 때가 정해진 해금뿐이고, 동봉 세트 19 데이터에는 적어도 하나 있다.
        assertTrue(timed.isNotEmpty())
        assertTrue(timed.all { it.timed && "스테이지" in it.summary })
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
