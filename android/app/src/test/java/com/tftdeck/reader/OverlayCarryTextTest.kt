package com.tftdeck.reader

import com.tftdeck.reader.data.Buildup
import com.tftdeck.reader.data.BuildupLevel
import com.tftdeck.reader.data.BuildupOption
import com.tftdeck.reader.data.BuildupOrigin
import com.tftdeck.reader.data.BuildupPick
import com.tftdeck.reader.data.BuildupPlanner
import com.tftdeck.reader.data.BuildupSource
import com.tftdeck.reader.data.Catalog
import com.tftdeck.reader.data.CatalogEntry
import com.tftdeck.reader.data.CatalogIndex
import com.tftdeck.reader.data.Deck
import com.tftdeck.reader.data.DeckKeys
import com.tftdeck.reader.data.FeedJson
import com.tftdeck.reader.data.ItemRef
import com.tftdeck.reader.data.Placement
import com.tftdeck.reader.data.Stage
import com.tftdeck.reader.data.TraitRef
import com.tftdeck.reader.data.descriptionTraits
import com.tftdeck.reader.data.itemNameParts
import com.tftdeck.reader.data.traitLabel
import com.tftdeck.reader.data.Unit as DeckUnit
import com.tftdeck.reader.overlay.overlayBuildFaces
import com.tftdeck.reader.overlay.overlayCarryUnit
import com.tftdeck.reader.overlay.overlayRecipes
import com.tftdeck.reader.overlay.overlaySummaryLine
import com.tftdeck.reader.ui.components.cardDescription
import com.tftdeck.reader.ui.components.wrapByTokens
import com.tftdeck.reader.ui.components.wrapTokens
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** 1.3.2 정리: 요약의 ★·캐리 아이템·조합(B1·D1·E3), 특성 순서(B7), 이름 안에서 끊지 않는 줄바꿈(B8). */
class OverlayCarryTextTest {

    private val items3 = listOf(ItemRef("i1", "피바라기"), ItemRef("i1", "피바라기"), ItemRef("i2", "무한의 대검"))

    @Test
    fun `통계 구성 얼굴의 성급은 최종 보드에서 빌린다`() {
        val deck = Deck(
            units = listOf(
                DeckUnit(id = "a", star = 3),
                DeckUnit(id = "b", star = 2),
                DeckUnit(id = "p", star = 3, kind = DeckKeys.KIND_PET),
            ),
            buildup = Buildup(
                global = BuildupSource(
                    levels = listOf(
                        BuildupLevel(level = 6, options = listOf(BuildupOption(units = listOf("a", "b", "c", "p"), carryId = "a"))),
                    ),
                ),
            ),
        )
        val faces = overlayBuildFaces(deck, BuildupPlanner.topPick(deck, 6)!!)
        // 리롤 덱의 3성 목표가 요약에서도 보인다. 최종 보드에 없는 유닛과 소환물은 1.
        assertEquals(mapOf("a" to 3, "b" to 2, "c" to 1, "p" to 1), faces.associate { it.id to it.star })
    }

    @Test
    fun `캐리 아이템 줄은 고른 레벨 캐리가 아이템을 들면 그 유닛, 아니면 캐리 순위 첫째`() {
        val deck = Deck(
            units = listOf(
                DeckUnit(id = "a", name = "아리", carryRank = 1, items = items3),
                DeckUnit(id = "b", name = "바루스", carryRank = 2, items = listOf(ItemRef("i3", "구인수의 격노검"))),
                DeckUnit(id = "c", name = "코르키"),
            ),
        )
        fun statPick(carry: String, vararg units: String) =
            BuildupPick(BuildupOrigin.GLOBAL, 6, units.toList(), option = BuildupOption(units = units.toList(), carryId = carry))
        assertEquals("b", overlayCarryUnit(deck, statPick("b", "b", "c"))?.id)
        // 그 레벨 캐리가 최종 보드에서 아이템을 들지 않으면 덱 캐리 순위 첫째.
        assertEquals("a", overlayCarryUnit(deck, statPick("c", "c"))?.id)
        assertEquals("a", overlayCarryUnit(deck, null)?.id)
        // 작가 단계는 칸의 캐리 표시를 쓴다.
        val author = BuildupPick(BuildupOrigin.AUTHOR, 8, listOf("a", "b"), stage = Stage(units = listOf(Placement("a"), Placement("b", carry = true))))
        assertEquals("b", overlayCarryUnit(deck, author)?.id)
        // 아이템을 든 캐리가 없으면 줄이 없다.
        assertNull(overlayCarryUnit(Deck(units = listOf(DeckUnit(id = "c"))), null))
    }

    @Test
    fun `조합은 같은 아이템을 접고 catalog 에 빠진 재료는 대체 이름과 그림`() {
        val catalog = CatalogIndex(
            Catalog(
                items = listOf(
                    CatalogEntry(id = "i1", name = "피바라기", components = listOf("DA_Component_BFSword", "DA_Component_NegatronCloak")),
                    CatalogEntry(id = "i2", name = "무한의 대검", components = listOf("DA_Component_BFSword", "DA_Component_SparringGloves")),
                    CatalogEntry(id = "i4", name = "전략가의 왕관", components = listOf("DA_Component_Spatula", "DA_Component_FryingPan")),
                    CatalogEntry(id = "DA_Component_BFSword", name = "B.F. 대검", icon = "items/bf.png"),
                    CatalogEntry(id = "DA_Component_NegatronCloak", name = "음전자 망토", icon = "items/neg.png"),
                ),
            ),
        )
        val recipes = overlayRecipes(items3, catalog)
        assertEquals(listOf("피바라기" to 2, "무한의 대검" to 1), recipes.map { it.item.name to it.count })
        assertEquals(listOf("B.F. 대검", "음전자 망토"), recipes[0].components.map { it.name })
        assertEquals("items/bf.png", recipes[0].components[0].icon)
        // catalog 에 없는 재료: 알려진 이름 + metatft 그림 주소, 모르는 재료는 id 끝부분.
        val crown = overlayRecipes(listOf(ItemRef("i4", "전략가의 왕관")), catalog).single().components
        assertEquals(listOf("뒤집개", "프라이팬"), crown.map { it.name })
        assertEquals("https://cdn.metatft.com/file/metatft/items/da_component_spatula.png", crown[0].icon)
        assertEquals("SparringGloves", recipes[1].components[1].name)
        // 재료를 모르는 아이템(특수 아이템)은 재료가 비고, catalog 가 없어도 아이템 줄은 만든다.
        assertTrue(overlayRecipes(listOf(ItemRef("x", "야수의 두루마리")), catalog).single().components.isEmpty())
        assertEquals(2, overlayRecipes(items3, null).size)
    }

    @Test
    fun `설명 특성은 별칭 특성이 맨 앞, 나머지는 주 특성 순서`() {
        val deck = Deck(
            alias = "K/DA 아리",
            mainTraits = listOf(TraitRef(name = "HEARTSTEEL", count = 3), TraitRef(name = "K/DA", count = 3)),
            traits = listOf(TraitRef(name = "HEARTSTEEL", count = 3), TraitRef(name = "K/DA", count = 3), TraitRef(name = "선봉대", count = 2)),
        )
        assertEquals(listOf("K/DA 3", "HEARTSTEEL 3"), descriptionTraits(deck).map(::traitLabel))
        // 별칭 특성이 주 특성에 없어도(전체 특성의 한 행) 맨 앞.
        assertEquals(listOf("선봉대 2", "HEARTSTEEL 3"), descriptionTraits(deck.copy(alias = "선봉대 레오나")).map(::traitLabel))
        // 이름이 겹치면 긴 특성: '악의 여단 아리' 는 '악의' 가 아니라 '악의 여단'.
        val long = Deck(alias = "악의 여단 아리", traits = listOf(TraitRef(name = "악의", count = 2), TraitRef(name = "악의 여단", count = 7)))
        assertEquals("악의 여단 7", descriptionTraits(long).first().let(::traitLabel))
        // 별칭이 특성으로 시작하지 않으면 주 특성 순서 그대로.
        assertEquals(listOf("HEARTSTEEL 3", "K/DA 3"), descriptionTraits(deck.copy(alias = "아리 리롤")).map(::traitLabel))
    }

    @Test
    fun `동봉 데이터 - 카드와 오버레이 요약의 첫 특성은 목록 줄 설명의 특성과 같다`() {
        val feed = FeedJson.decodeFeed(File("src/main/assets/decks.json").readText())
        var checked = 0
        feed.decks.forEach { deck ->
            val labels = (deck.traits + deck.mainTraits).map(::traitLabel).toSet()
            // 수집기 설명 '{운영} · {별칭 특성 n} · {아이템}' 의 특성 마디.
            val listed = deck.summary.split(" · ").firstOrNull { it in labels } ?: return@forEach
            checked++
            assertEquals(deck.id, listed, descriptionTraits(deck).firstOrNull()?.let(::traitLabel))
            assertEquals(deck.id, listed, cardDescription(deck).split(" · ").firstOrNull { it in labels })
            assertEquals(deck.id, listed, overlaySummaryLine(deck).split(" · ").firstOrNull { it in labels })
        }
        assertTrue("특성 마디가 있는 덱 $checked / ${feed.decks.size}", checked * 2 >= feed.decks.size)
    }

    @Test
    fun `줄바꿈 덩이는 마디와 이름이고 이름 안에서 끊지 않는다`() {
        val text = "빠른 8레벨 · 클래식 4 · 무한의 대검·최후의 속삭임·죽음의 검"
        val tokens = wrapTokens(text)
        assertEquals(listOf("빠른 8레벨 · ", "클래식 4 · ", "무한의 대검·", "최후의 속삭임·", "죽음의 검"), tokens)
        assertEquals(text, tokens.joinToString(""))
        val width: (String) -> Float = { it.length.toFloat() }
        // 다음 이름이 다 들어가지 않으면 그 앞에서 바꾼다 — '죽음의 / 검' 처럼 이름 안에서 끊지 않는다.
        assertEquals("빠른 8레벨 · 클래식 4 · 무한의 대검·\n최후의 속삭임·죽음의 검", wrapByTokens(tokens, 24f, width))
        // 줄 끝 마디 구분자의 공백은 지운다.
        assertEquals("빠른 8레벨 · 클래식 4 ·\n무한의 대검·최후의 속삭임·죽음의 검", wrapByTokens(tokens, 20f, width))
        // 다 들어가면 그대로, 한 덩이가 줄보다 길면 그 덩이 혼자 한 줄.
        assertEquals(text, wrapByTokens(tokens, 100f, width))
        assertEquals("빠른 8레벨 ·\n클래식 4 ·\n무한의 대검·\n최후의 속삭임·\n죽음의 검", wrapByTokens(tokens, 3f, width))
        assertEquals(listOf(""), wrapTokens(""))
    }

    @Test
    fun `같은 아이템 이름은 한 번만 쓰고 ×2 로 접는다`() {
        assertEquals(listOf("피바라기×2", "무한의 대검"), itemNameParts(items3))
        assertEquals(emptyList<String>(), itemNameParts(listOf(ItemRef("x", " "))))
    }
}
