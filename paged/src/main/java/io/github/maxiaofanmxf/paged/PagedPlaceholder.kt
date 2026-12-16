package io.github.maxiaofanmxf.paged

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DefaultPlaceholderColor = Color.White.copy(alpha = 0.7f)
private val DefaultEmptyColor = Color(0xFFD7D7D7)

/** 首屏 Loading*/
@Composable
fun DefFirstLoadingContent(
    modifier: Modifier = Modifier,
    color: Color = DefaultPlaceholderColor,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            modifier = Modifier
                .padding(bottom = 150.dp)
                .size(28.dp),
            color = color,
            strokeWidth = 2.dp,
        )
    }
}

/** 空列表 */
@Composable
fun DefEmptyContent(
    modifier: Modifier = Modifier,
    text: String = "No data",
    color: Color = DefaultEmptyColor,
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            modifier = Modifier.padding(bottom = 150.dp),
            text = text,
            color = color,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
        )
    }
}

/** 列表底部加载中 */
@Composable
fun DefLoadMoreContent(
    modifier: Modifier = Modifier,
    text: String = "Loading",
    color: Color = DefaultPlaceholderColor,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(20.dp),
            color = color,
            strokeWidth = 2.dp,
        )
        Text(
            modifier = Modifier.padding(horizontal = 10.dp),
            text = text,
            color = color,
            fontSize = 12.sp,
        )
    }
}
