package io.github.maxiaofanmxf.paged

import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun <T> PagedColumn(
    modifier: Modifier = Modifier,
    key: ((item: T) -> Any)? = null,
    state: PagedState<T>,
    listState: LazyListState = rememberLazyListState(),
    onLoadMore: () -> Unit,
    preloadCount: Int = 3,
    reverseLayout: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    verticalArrangement: Arrangement.Vertical = if (!reverseLayout) Arrangement.Top else Arrangement.Bottom,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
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
        PagedColumnContent(
            modifier = modifier,
            key = key,
            state = state,
            listState = listState,
            onLoadMore = onLoadMore,
            preloadCount = preloadCount,
            contentPadding = contentPadding,
            reverseLayout = reverseLayout,
            verticalArrangement = verticalArrangement,
            horizontalAlignment = horizontalAlignment,
            flingBehavior = flingBehavior,
            loadMoreContent = loadMoreContent,
            itemContent = itemContent,
        )
    }
}

@Composable
private fun <T> PagedColumnContent(
    modifier: Modifier,
    key: ((item: T) -> Any)?,
    state: PagedState<T>,
    listState: LazyListState,
    onLoadMore: () -> Unit,
    preloadCount: Int,
    contentPadding: PaddingValues,
    reverseLayout: Boolean,
    verticalArrangement: Arrangement.Vertical,
    horizontalAlignment: Alignment.Horizontal,
    flingBehavior: FlingBehavior,
    loadMoreContent: @Composable () -> Unit,
    itemContent: @Composable (item: T) -> Unit,
) {
    val shouldLoadMore by remember(preloadCount) {
        derivedStateOf {
            val info = listState.layoutInfo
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

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = listState,
        contentPadding = contentPadding,
        reverseLayout = reverseLayout,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        flingBehavior = flingBehavior,
    ) {
        items(
            items = state.items,
            key = key,
        ) { item ->
            itemContent(item)
        }
        if (state.isLoadingMore) {
            item(key = "paged_lazy_column_load_more") {
                loadMoreContent()
            }
        }
    }
}
