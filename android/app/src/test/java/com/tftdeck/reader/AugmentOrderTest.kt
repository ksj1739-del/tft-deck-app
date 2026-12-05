package com.tftdeck.reader

import com.tftdeck.reader.data.AugmentStat
import com.tftdeck.reader.ui.screens.DeckDetailLogic
import com.tftdeck.reader.ui.screens.DeckDetailLogic.AugmentLine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** 덱 상세 추천 증강(B4): 숫자 없이 순서로만, 고른 시점이면 그 시점 등수 순. */
class AugmentOrderTest {

    private fun line(id: String, n: Int = 1000, stage: List<Double?> = emptyList(), low: List<Boolean> = emptyList(), tag: String? = null) =
        AugmentLine(id, id, null, tag, AugmentStat(id = id, name = id, n = n, avg = 2.5, stage = stage, stageLowSample = low))

    @Test
    fun `시점 등수는 표본이 넉넉하고 그 시점 값이 있을 때만`() {
        assertEquals(2.1, DeckDetailLogic.stageAvg(line("a", stage = listOf(2.1, 2.4, null)).stat, 0)!!, 1e-9)
        assertNull(DeckDetailLogic.stageAvg(line("a", stage = listOf(2.1, 2.4, null)).stat, 2))
        assertNull(DeckDetailLogic.stageAvg(line("a", n = 299, stage = listOf(2.1)).stat, 0))
        assertNull(DeckDetailLogic.stageAvg(line("a", stage = listOf(2.1), low = listOf(true)).stat, 0))
        assertNull(DeckDetailLogic.stageAvg(null, 0))
    }

    @Test
    fun `시점을 고르면 그 시점 등수 순, 값이 없는 행은 원래 순서로 뒤에`() {
        val lines = listOf(
            line("작가", tag = "작가"),
            line("b", stage = listOf(2.6, 2.2)),
            line("c", stage = listOf(2.3, 2.9)),
            line("d", stage = listOf(null, 2.0)),
        )
        assertEquals(lines, DeckDetailLogic.orderForStage(lines, null))
        assertEquals(listOf("c", "b", "작가", "d"), DeckDetailLogic.orderForStage(lines, 0).map { it.id })
        assertEquals(listOf("d", "b", "c", "작가"), DeckDetailLogic.orderForStage(lines, 1).map { it.id })
        // 순서를 바꿀 수 있을 때(어느 시점이든 값 있는 행이 둘 이상)만 시점 칩을 둔다.
        assertTrue(DeckDetailLogic.hasStageValues(lines))
        assertFalse(DeckDetailLogic.hasStageValues(lines.take(2)))
    }
}
