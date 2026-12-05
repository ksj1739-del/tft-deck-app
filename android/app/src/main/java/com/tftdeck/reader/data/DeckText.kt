package com.tftdeck.reader.data

/**
 * 설명 줄(앱 카드·오버레이 요약)에 적을 특성(B7). 별칭('{특성} {캐리}')의 특성을 맨 앞에 두고, 나머지는 주 특성 순서대로
 * [max] 개까지. 주 특성이 없는 덱은 전체 특성을 인원 많은 순으로 본다.
 *
 * 오버레이 목록 줄은 수집기 설명('{운영} · {별칭 특성 n} · {아이템}')을 그대로 쓴다. 카드와 요약도 별칭 특성을 앞에 두면
 * 세 화면의 첫 특성이 같아진다. 예전에는 카드·요약이 주 특성 순서를 따라 69덱 중 7덱에서 목록 줄과 첫 특성이 달랐다
 * ('HEARTSTEEL 3' 과 'K/DA 3').
 */
fun descriptionTraits(deck: Deck, max: Int = 2): List<TraitRef> {
    val pool = deck.mainTraits.filter { it.name.isNotBlank() }
        .ifEmpty { deck.traits.filter { it.name.isNotBlank() }.sortedByDescending { it.count } }
    val lead = aliasTrait(deck)
    val rest = pool.filterNot { lead != null && it.name.trim() == lead.name.trim() }
    return (listOfNotNull(lead) + rest).take(max)
}

/**
 * 별칭 앞머리의 특성: 별칭이 '{특성 이름} ' 으로 시작하는(또는 특성 이름뿐인) 특성 가운데 이름이 가장 긴 것(같으면 주 특성 쪽).
 * 수집기는 별칭 특성을 덱 traits 의 한 행에서 고르므로 인원도 그 행 값이다. 별칭이 특성으로 시작하지 않으면 null.
 */
fun aliasTrait(deck: Deck): TraitRef? {
    val alias = deck.displayAlias.trim()
    return (deck.mainTraits + deck.traits)
        .filter { trait ->
            val name = trait.name.trim()
            name.isNotEmpty() && (alias == name || alias.startsWith("$name "))
        }
        .maxByOrNull { it.name.trim().length }
}

/** 설명 줄의 특성 한 칸: '{이름} {인원}'(인원을 모르면 이름만). */
fun traitLabel(trait: TraitRef): String =
    if (trait.count > 0) "${trait.name.trim()} ${trait.count}" else trait.name.trim()

/**
 * 아이템 이름을 순서대로. 같은 아이템 여러 개는 한 번만 '{이름}×2' 로 접는다(수집기 item_names 와 같은 규칙, B8).
 * 이름이 빈 아이템은 뺀다.
 */
fun itemNameParts(items: List<ItemRef>): List<String> {
    val counts = LinkedHashMap<String, Int>()
    items.forEach { item ->
        val name = item.name.trim()
        if (name.isNotEmpty()) counts[name] = (counts[name] ?: 0) + 1
    }
    return counts.map { (name, count) -> if (count == 1) name else "$name×$count" }
}
