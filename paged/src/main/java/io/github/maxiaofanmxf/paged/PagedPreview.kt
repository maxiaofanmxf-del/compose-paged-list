package io.github.maxiaofanmxf.paged

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.toImmutableList


@Preview(showBackground = true, backgroundColor = 0xFF90603A)
@Composable
private fun PagedColumnPreview() {
    PagedColumn(
        key = { it },
        state = PagedState(
            items = (1..6).map { "Item $it" }.toImmutableList(),
            everSuccess = true,
            hasMore = true,
            isLoadingMore = true,
        ),
        onLoadMore = {},
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) { item ->
        Text(
            text = item,
            color = Color.White,
            modifier = Modifier.padding(12.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF90603A)
@Composable
private fun PagedGridPreview() {
    PagedGrid(
        key = { it },
        state = PagedState(
            items = (1..6).map { "Item $it" }.toImmutableList(),
            everSuccess = true,
            hasMore = true,
            isLoadingMore = true,
        ),
        columns = GridCells.Fixed(2),
        onLoadMore = {},
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(11.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) { item ->
        Text(
            text = item,
            color = Color.White,
            modifier = Modifier.padding(12.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF90603A)
@Composable
private fun PagedEmptyPreview() {
    PagedColumn(
        state = PagedState<String>(
            everSuccess = true,
            hasMore = false,
        ),
        onLoadMore = {},
    ) { }
}

@Preview(showBackground = true, backgroundColor = 0xFF90603A)
@Composable
private fun PagedFirstLoadingPreview() {
    PagedColumn(
        state = PagedState<String>(isFirstLoading = true),
        onLoadMore = {},
    ) { }
}