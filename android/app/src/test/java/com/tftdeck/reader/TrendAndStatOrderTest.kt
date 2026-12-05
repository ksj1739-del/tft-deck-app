package com.tftdeck.reader

import com.tftdeck.reader.data.Deck
import com.tftdeck.reader.data.DeckKeys
import com.tftdeck.reader.data.DeckStats
import com.tftdeck.reader.data.displayTrend
import com.tftdeck.reader.ui.components.PICK_NOT_COMPARABLE
import com.tftdeck.reader.ui.components.statCells
import com.tftdeck.reader.ui.screens.DeckSourceText
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** 추세 ▲▼ 한 규칙(B6)과 카드 수치 칸 순서(B9). */
class TrendAndStatOrderTest {

    @Test
    fun `추세는 평균 등수가 0점3등 이상 바뀔 때만, 값이 없으면 수집기 trend`() {
        // 보고서의 예: 0.33 나빠진 K/DA 아리는 ▼, 0.08 나빠진 펜타킬 베인은 표시 없음.
        assertEquals("down", DeckStats(avgDiff = 0.33, trend = "flat").displayTrend())
        assertEquals("flat", DeckStats(avgDiff = 0.08, trend = "down").displayTrend())
        assertEquals("up", DeckStats(avgDiff = -0.3, trend = "flat").displayTrend())
        assertEquals("flat", DeckStats(avgDiff = -0.29).displayTrend())
        assertEquals("up", DeckStats(avgDiff = null, trend = "up").displayTrend())
        assertEquals("flat", DeckStats(avgDiff = Double.NaN, trend = "flat").displayTrend())
    }

    @Test
    fun `출처 시트에 추세 근거 한 줄, metatft 조합 덱은 전 구간 공통`() {
        val meta = Deck(kind = DeckKeys.KIND_META, stats = mapOf("goldem" to DeckStats(avgDiff = 0.33)))
        assertEquals("추세 ▼ · 최근 평균 등수 +0.33등(0.3등 이상 바뀌면 ▲▼) · 전 구간 공통", DeckSourceText.trendLine(meta, "goldem"))
        val china = Deck(kind = DeckKeys.KIND_GROUP, stats = mapOf("goldem" to DeckStats(avgDiff = -0.08)))
        assertEquals("추세 표시 없음 · 최근 평균 등수 −0.08등(0.3등 이상 바뀌면 ▲▼)", DeckSourceText.trendLine(china, "goldem"))
        assertNull(DeckSourceText.trendLine(china, "master"))
        assertNull(DeckSourceText.trendLine(Deck(stats = mapOf("goldem" to DeckStats())), "goldem"))
    }

    @Test
    fun `카드 수치 칸은 상세와 같은 평균 등수 · TOP4 · 픽률 · 승률 순`() {
        val stats = DeckStats(avg = 4.12, top4 = 0.551, pick = 0.034, win = 0.12)
        assertEquals(listOf("평균 등수", "TOP4", "픽률", "승률"), statCells(stats).map { it.first })
        assertEquals(listOf("4.12", "55.1%", "3.4%"), statCells(stats, showWin = false).map { it.second })
        assertEquals(PICK_NOT_COMPARABLE, statCells(stats, showWin = false, pickAvailable = false)[2].second)
    }
}
