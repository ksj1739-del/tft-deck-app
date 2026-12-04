package com.tftdeck.reader.data

/**
 * 챔피언 얼굴 귀퉁이 표시(세트 19 부터).
 *  - [unlock]: 상점에 바로 나오지 않고 그 판에서 조건을 채우면 열리는 해금 챔피언.
 *  - [hero]: 그 챔피언 전용 영웅 증강이 있는 챔피언. [heroIcon] 은 그 증강 그림(절대 주소, 없으면 null).
 */
data class ChampionMark(val unlock: Boolean, val hero: Boolean, val heroIcon: String? = null)

/** catalog 의 해금 조건·영웅 증강으로 표시 지도를 만든다(옛 피드는 둘 다 없어 빈 지도). */
fun championMarks(catalog: Catalog): Map<String, ChampionMark> =
    catalog.champions.mapNotNull { entry ->
        val unlock = entry.unlock?.conditions?.isNotEmpty() == true
        val hero = entry.heroAugments.isNotEmpty()
        if (unlock || hero) {
            entry.id to ChampionMark(unlock, hero, entry.heroAugments.firstNotNullOfOrNull { it.icon?.takeIf(String::isNotBlank) })
        } else {
            null
        }
    }.toMap()

/**
 * 지금 화면에 올린 덱 피드의 표시 지도. 앱과 오버레이가 같은 프로세스에서 [DeckRepository] 하나를 쓰므로, 피드를 올릴 때
 * 여기를 한 번 채우면 덱 카드·덱 상세·오버레이 얼굴이 따로 엮지 않아도 같은 표시를 단다. 피드가 바뀌면 화면도 다시 그려지므로
 * 얼굴은 값을 구독하지 않고 그때그때 읽는다.
 */
object ChampionMarksStore {
    @Volatile
    var current: Map<String, ChampionMark> = emptyMap()
        private set

    fun update(catalog: Catalog) {
        current = championMarks(catalog)
    }
}
