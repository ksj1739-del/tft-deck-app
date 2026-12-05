package com.tftdeck.reader.data

/**
 * 추세 ▲▼ 의 한 규칙(B6): 최근 평균 등수 변화([DeckStats.avgDiff], 지금 − 전)가 [TREND_THRESHOLD]등 이상 좋아지면(등수가
 * 내려가면) [TREND_UP], 그만큼 나빠지면 [TREND_DOWN], 그 사이는 [TREND_FLAT]. 변화 값이 없는 덱(옛 피드)만 수집기가 매긴
 * trend 를 쓴다. 카드·상세의 표시와 '상승' 정렬이 모두 이 값을 쓴다.
 *
 * 예전에는 수집기 규칙(평균 0.05 와 픽률이 함께 움직여야 함)을 그대로 보여 줘, 0.33 나빠진 K/DA 아리에는 표시가 없는데
 * 0.08 나빠진 펜타킬 베인에는 ▼ 가 붙었다. metatft 조합 덱의 변화 값은 구간마다 같다(전 구간 공통).
 */
fun DeckStats.displayTrend(): String {
    val diff = avgDiff?.takeIf { it.isFinite() } ?: return trend
    return when {
        diff <= -TREND_THRESHOLD -> TREND_UP
        diff >= TREND_THRESHOLD -> TREND_DOWN
        else -> TREND_FLAT
    }
}

/** ▲▼ 를 붙이는 평균 등수 변화 문턱(등). 세트 19 첫 주 66덱 중 28덱에 표시가 붙는 정도다. */
const val TREND_THRESHOLD = 0.3

const val TREND_UP = "up"
const val TREND_DOWN = "down"
const val TREND_FLAT = "flat"
