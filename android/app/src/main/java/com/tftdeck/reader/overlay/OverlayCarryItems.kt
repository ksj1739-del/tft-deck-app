package com.tftdeck.reader.overlay

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tftdeck.reader.data.BuildupPick
import com.tftdeck.reader.data.CatalogIndex
import com.tftdeck.reader.data.Deck
import com.tftdeck.reader.data.ItemRef
import com.tftdeck.reader.data.Unit as DeckUnit
import com.tftdeck.reader.ui.components.ItemIcons

/**
 * 캐리 아이템 줄(D1)에 올릴 유닛: 고른 레벨 구성의 캐리(작가 단계 칸 값 → 통계 옵션 캐리 id)가 최종 보드에서 아이템을 들면
 * 그 유닛, 아니면 덱 캐리 순위에서 아이템을 든 첫 유닛. 아이템을 든 캐리가 없으면 null(줄을 두지 않는다).
 */
internal fun overlayCarryUnit(deck: Deck, pick: BuildupPick?): DeckUnit? {
    val pickCarry = pick?.let { p -> p.stage?.units.orEmpty().firstOrNull { it.carry }?.id ?: p.option?.carryId }
    return pickCarry?.let { id -> deck.units.firstOrNull { it.id == id && !it.isPet && it.items.isNotEmpty() } }
        ?: deck.carries.firstOrNull { !it.isPet && it.items.isNotEmpty() }
}

/** 펼친 캐리 아이템 한 줄: 아이템, 같은 아이템 수(2면 '×2'), 조합 재료(재료를 모르는 아이템은 빈 목록). */
internal data class OverlayRecipe(val item: ItemRef, val count: Int, val components: List<ItemRef>)

/**
 * 캐리 아이템의 조합(E3). 같은 아이템은 한 줄로 접고([OverlayRecipe.count]), 재료는 catalog 완성 아이템의 components 로 푼다.
 * 재료가 catalog 에 없으면(세트 19 피드는 뒤집개·프라이팬이 빠져 있다) [componentRef] 의 대체 이름·그림을 쓴다.
 */
internal fun overlayRecipes(items: List<ItemRef>, catalog: CatalogIndex?): List<OverlayRecipe> {
    val counts = LinkedHashMap<String, Pair<ItemRef, Int>>()
    items.forEach { item ->
        val key = item.id.ifBlank { item.name }
        counts[key] = (counts[key]?.first ?: item) to ((counts[key]?.second ?: 0) + 1)
    }
    return counts.values.map { (item, count) ->
        val components = catalog?.items?.get(item.id)?.components.orEmpty().map { componentRef(it, catalog) }
        OverlayRecipe(item, count, components)
    }
}

/**
 * 재료 하나. catalog 에 있으면 그 이름·그림, 없으면 알려진 재료 이름과 metatft 그림 주소(도감 통계 items.json 과 같은 주소),
 * 그것도 모르면 id 끝부분.
 */
internal fun componentRef(id: String, catalog: CatalogIndex?): ItemRef {
    catalog?.items?.get(id)?.let { return ItemRef(it.id, it.name, it.icon) }
    val name = COMPONENT_NAMES[id] ?: id.substringAfterLast('_')
    val icon = if (id.startsWith(COMPONENT_PREFIX)) "$METATFT_ITEM_ICONS${id.lowercase()}.png" else null
    return ItemRef(id, name, icon)
}

private const val COMPONENT_PREFIX = "DA_Component_"
private const val METATFT_ITEM_ICONS = "https://cdn.metatft.com/file/metatft/items/"

/** catalog 에 빠지기도 하는 재료의 한국어 이름(도감 통계 items.json 과 같은 이름). */
private val COMPONENT_NAMES = mapOf(
    "DA_Component_Spatula" to "뒤집개",
    "DA_Component_FryingPan" to "프라이팬",
)

/**
 * 캐리 아이템 줄(D1·E3). 접히면 '{캐리 이름} [아이템][아이템][아이템] ⌄' 한 줄(아이콘 20dp). 누르면(캐리 얼굴을 눌러도)
 * 아이템마다 '[아이템] 이름 ×2   [재료][재료]' 로 편다. 아이템 이름·조합은 '넓게 보기' 를 몰라도 여기서 본다.
 */
@Composable
internal fun CarryItems(
    unit: DeckUnit,
    recipes: List<OverlayRecipe>,
    assetBase: String,
    open: Boolean,
    onToggle: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxWidth()
            .clickable(onClickLabel = if (open) "아이템 조합 접기" else "아이템 조합 펴기", onClick = onToggle),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                unit.name,
                color = OverlaySubtext,
                style = OverlayType.label,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
            )
            Spacer(Modifier.width(6.dp))
            ItemIcons(unit.items.take(CARRY_ITEMS), assetBase, size = ITEM_ICON, spacing = 3.dp)
            Spacer(Modifier.weight(1f))
            Icon(
                if (open) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = null,
                tint = OverlayMuted,
                modifier = Modifier.size(16.dp),
            )
        }
        if (open) {
            recipes.forEach { recipe -> RecipeLine(recipe, assetBase) }
        }
    }
}

/** 펼친 조합 한 줄: 아이템 그림 · 이름(×2) · 재료 그림. */
@Composable
private fun RecipeLine(recipe: OverlayRecipe, assetBase: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        ItemIcons(listOf(recipe.item), assetBase, size = ITEM_ICON)
        Spacer(Modifier.width(6.dp))
        Text(
            recipe.item.name + if (recipe.count > 1) " ×${recipe.count}" else "",
            color = OverlayText,
            style = OverlayType.label,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        if (recipe.components.isNotEmpty()) {
            Spacer(Modifier.width(6.dp))
            ItemIcons(recipe.components, assetBase, size = COMPONENT_ICON, spacing = 2.dp)
        }
    }
}

/** 캐리 아이템 칸 수. */
private const val CARRY_ITEMS = 3

/** 아이템 아이콘(dp). 아이콘 크기는 16·20·24 만 쓴다(MASTER 규칙 4). */
private const val ITEM_ICON = 20

/** 재료 아이콘(dp). */
private const val COMPONENT_ICON = 16
