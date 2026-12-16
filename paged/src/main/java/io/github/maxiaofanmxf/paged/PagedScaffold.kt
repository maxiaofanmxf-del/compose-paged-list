package io.github.maxiaofanmxf.paged

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
fun PagedScaffold(
    state: PagedState<*>,
    firstLoadingContent: @Composable () -> Unit,
    emptyContent: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    when {
        state.isFirstLoading -> firstLoadingContent()
        state.everSuccess && state.items.isEmpty() -> emptyContent()
        else -> content()
    }
}

/**
 * 根据可见区间判断是否接近底部、需要加载更多。
 */
fun shouldLoadMoreByIndex(
    lastVisibleIndex: Int?,
    totalItemsCount: Int,
    preloadCount: Int,
): Boolean {
    if (lastVisibleIndex == null || totalItemsCount <= 0) return false
    val threshold = (totalItemsCount - preloadCount).coerceAtLeast(0)
    return lastVisibleIndex >= threshold
}

/** 在接近底部且状态允许时触发 [onLoadMore] */
@Composable
fun PagedLoadMoreEffect(
    shouldLoadMore: Boolean,
    state: PagedState<*>,
    onLoadMore: () -> Unit,
) {
    LaunchedEffect(
        shouldLoadMore,
        state.hasMore,
        state.isLoadingMore,
        state.isRefreshing,
        state.isFirstLoading,
    ) {
        val canLoadMore = shouldLoadMore &&
                state.hasMore &&
                !state.isLoadingMore &&
                !state.isRefreshing &&
                !state.isFirstLoading
        if (canLoadMore) {
            onLoadMore()
        }
    }
}
