package io.github.maxiaofanmxf.paged

import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun <T> PagedGrid(
    modifier: Modifier = Modifier,
    key: ((item: T) -> Any)? = null,
    state: PagedState<T>,
    columns: GridCells,
    gridState: LazyGridState = rememberLazyGridState(),
    onLoadMore: () -> Unit,
    preloadCount: Int = 3,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(0.dp),
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(0.dp),
    flingBehavior: FlingBehavior = ScrollableDefaults.flingBehavior(),
    firstLoadingContent: @Composable () -> Unit = { DefFirstLoadingContent() },
    emptyContent: @Composable () -> Unit = { DefEmptyContent() },
    loadMoreContent: @Composable () -> Unit = { DefLoadMoreContent() },
    itemContent: @Composable (item: T) -> Unit,
) {
    PagedScaffold(
        state = state,
        firstLoadingContent = firstLoadingContent,
        emptyContent = emptyContent,
    ) {
        PagedGridContent(
            modifier = modifier,
            key = key,
            state = state,
            columns = columns,
            gridState = gridState,
            onLoadMore = onLoadMore,
            preloadCount = preloadCount,
            contentPadding = contentPadding,
            horizontalArrangement = horizontalArrangement,
            verticalArrangement = verticalArrangement,
            flingBehavior = flingBehavior,
            loadMoreContent = loadMoreContent,
            itemContent = itemContent,
        )
    }
}

@Composable
private fun <T> PagedGridContent(
    modifier: Modifier,
    key: ((item: T) -> Any)?,
    state: PagedState<T>,
    columns: GridCells,
    gridState: LazyGridState,
    onLoadMore: () -> Unit,
    preloadCount: Int,
    contentPadding: PaddingValues,
    horizontalArrangement: Arrangement.Horizontal,
    verticalArrangement: Arrangement.Vertical,
    flingBehavior: FlingBehavior,
    loadMoreContent: @Composable () -> Unit,
    itemContent: @Composable (item: T) -> Unit,
) {
    val shouldLoadMore by remember(preloadCount) {
        derivedStateOf {
            val info = gridState.layoutInfo
            shouldLoadMoreByIndex(
                lastVisibleIndex = info.visibleItemsInfo.lastOrNull()?.index,
                totalItemsCount = info.totalItemsCount,
                preloadCount = preloadCount,
            )
        }
    }
    PagedLoadMoreEffect(
        shouldLoadMore = shouldLoadMore,
        state = state,
        onLoadMore = onLoadMore,
    )

    LazyVerticalGrid(
        columns = columns,
        state = gridState,
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding,
        horizontalArrangement = horizontalArrangement,
        verticalArrangement = verticalArrangement,
        flingBehavior = flingBehavior,
    ) {
        items(
            items = state.items,
            key = key,
        ) { item ->
            itemContent(item)
        }
        if (state.isLoadingMore) {
            item(
                key = "paged_lazy_grid_load_more",
                span = { GridItemSpan(maxLineSpan) },
            ) {
                loadMoreContent()
            }
        }
    }
}
