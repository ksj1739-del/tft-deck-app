package com.tftdeck.reader.ui.components

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints

/**
 * 이름 안에서 줄을 넘기지 않는 설명 글(B8). ' · ' 마디와 마디 안의 '·' 이름을 한 덩이([wrapTokens])로 보고, 다음 덩이가
 * 줄에 다 들어가지 않으면 그 앞에서 줄을 바꾼다. 플랫폼 줄바꿈은 이름 속 띄어쓰기에서 끊어 '죽음의 / 검',
 * '라바돈의 / 죽음모자' 처럼 이름이 갈렸다(API 35 에뮬레이터, 1.3.1 오버레이 목록).
 * 한 덩이가 한 줄보다 길면 그 덩이만 플랫폼 줄바꿈에 맡긴다. [maxLines] 를 넘으면 마지막 줄 끝을 말줄임한다.
 */
@Composable
fun NoBreakText(
    text: String,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
    maxLines: Int = Int.MAX_VALUE,
) {
    val measurer = rememberTextMeasurer()
    BoxWithConstraints(modifier) {
        val width = constraints.maxWidth
        val wrapped = remember(text, style, width) {
            if (width == Constraints.Infinity) {
                text
            } else {
                wrapByTokens(wrapTokens(text), width.toFloat()) { line ->
                    measurer.measure(line, style, softWrap = false, maxLines = 1).size.width.toFloat()
                }
            }
        }
        Text(wrapped, style = style, color = color, maxLines = maxLines, overflow = TextOverflow.Ellipsis)
    }
}

/**
 * 설명 글을 줄바꿈 덩이로 쪼갠다: ' · ' 로 나뉜 마디, 마디 안에서는 '·' 로 나뉜 이름. 덩이는 뒤따르는 구분자를 달고 있어
 * 덩이를 그대로 이으면 원래 글이 된다.
 */
internal fun wrapTokens(text: String): List<String> {
    val parts = text.split(PART_SEPARATOR)
    val out = ArrayList<String>()
    parts.forEachIndexed { i, part ->
        val names = part.split(NAME_SEPARATOR)
        names.forEachIndexed { j, name ->
            val separator = when {
                j < names.lastIndex -> NAME_SEPARATOR
                i < parts.lastIndex -> PART_SEPARATOR
                else -> ""
            }
            out += name + separator
        }
    }
    return out
}

/**
 * [tokens] 를 폭 [maxWidth] 인 줄에 차례로 채우고, 다음 덩이까지 넣으면 넘칠 때 그 앞에서 줄을 바꾼다('\n').
 * 줄 끝 구분자의 공백은 지운다(' · ' → ' ·'). [measure] 는 한 줄 글의 폭이다.
 */
internal fun wrapByTokens(tokens: List<String>, maxWidth: Float, measure: (String) -> Float): String {
    val lines = ArrayList<String>()
    var line = ""
    tokens.forEach { token ->
        line = when {
            line.isEmpty() -> token
            measure((line + token).trimEnd()) <= maxWidth -> line + token
            else -> {
                lines += line.trimEnd()
                token
            }
        }
    }
    if (line.isNotEmpty()) lines += line.trimEnd()
    return lines.joinToString("\n")
}

private const val PART_SEPARATOR = " · "
private const val NAME_SEPARATOR = "·"
