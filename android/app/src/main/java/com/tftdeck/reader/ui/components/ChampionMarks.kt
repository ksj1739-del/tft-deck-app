package com.tftdeck.reader.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.tftdeck.reader.data.ChampionMarksStore
import com.tftdeck.reader.ui.theme.FloaColors

/**
 * 얼굴 칸([BoxScope]) 안에 그 챔피언의 해금·영증 표시를 그린다(세트 19 부터).
 *  - 해금: 오른쪽 아래 자물쇠 — 상점에 바로 나오지 않고 그 판에서 조건을 채우면 열린다.
 *  - 영증: 왼쪽 아래에 그 챔피언 전용 영웅 증강 그림을 작게 — 사용자가 글자('영') 대신 증강 그림을 원했다(2026-12-04).
 *    그림은 그래파이트 테 원 안에 둔다(1.3.2). 그림 주소가 없으면 포인트 파랑 점만 둔다.
 * 조건·증강 이름은 덱 상세·도감·오버레이 요약에서 글로 본다. [id] 가 없거나 표시할 것이 없으면 아무것도 그리지 않는다.
 * 크기는 얼굴의 약 3분의 1(9~15dp)이고 얼굴 밖으로 조금 걸쳐 초상을 덜 가린다.
 */
@Composable
fun BoxScope.ChampionMarkBadges(id: String?, faceSize: Dp) {
    val mark = id?.let { ChampionMarksStore.current[it] } ?: return
    val badge = (faceSize * 0.36f).coerceIn(9.dp, 15.dp)
    val nudge = badge / 4
    if (mark.unlock) {
        MarkDisc(Modifier.align(Alignment.BottomEnd).offset(x = nudge, y = nudge), badge, FloaColors.SurfaceBright) {
            Icon(
                Icons.Filled.Lock,
                contentDescription = "해금",
                tint = FloaColors.OnSurface,
                modifier = Modifier.size(badge * 0.66f),
            )
        }
    }
    if (mark.hero) {
        val heroModifier = Modifier.align(Alignment.BottomStart).offset(x = -nudge, y = nudge)
        val icon = mark.heroIcon
        if (icon != null) {
            // 증강 그림은 원래 둥근 테 안에 있어 원으로 잘라도 알아볼 수 있다. 바깥 1dp 바탕색 테로 초상과 가르고,
            // 그 안 1dp 는 자물쇠 원과 같은 그래파이트 테(B11·D3) — 22dp 얼굴 위 9dp 그림이 보라 점으로 읽혔다.
            // border 는 그림 위에 그려지고 체인 앞쪽이 나중에 그려지므로 바탕색 테가 그래파이트 테의 바깥쪽을 덮는다.
            AsyncImage(
                model = icon,
                contentDescription = "영웅 증강",
                contentScale = ContentScale.Crop,
                modifier = heroModifier
                    .size(badge)
                    .clip(CircleShape)
                    .background(FloaColors.Background)
                    .border(1.dp, FloaColors.Background, CircleShape)
                    .border(2.dp, FloaColors.SurfaceBright, CircleShape),
            )
        } else {
            MarkDisc(heroModifier, badge * 0.7f, FloaColors.Primary) {}
        }
    }
}

@Composable
private fun MarkDisc(modifier: Modifier, size: Dp, color: Color, content: @Composable () -> Unit) {
    Box(
        modifier
            .size(size)
            .clip(CircleShape)
            .background(color)
            // 테두리는 초상 위에서도 갈리게 앱 바탕색(보라 금지, MASTER §2 — 해금은 그래파이트).
            .border(1.dp, FloaColors.Background, CircleShape)
            .padding(0.5.dp),
        contentAlignment = Alignment.Center,
    ) { content() }
}
