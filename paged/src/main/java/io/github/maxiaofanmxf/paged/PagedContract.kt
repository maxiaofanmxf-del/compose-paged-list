package io.github.maxiaofanmxf.paged

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * 通用分页列表 UI 状态。
 * 业务 UiState 可直接持有，或嵌套为 `list: PagedState<T>`。
 */
data class PagedState<T>(
    val items: ImmutableList<T> = persistentListOf(),   // 当前已展示的列表数据。
    val isFirstLoading: Boolean = false,                // 是否首屏加载中
    val isRefreshing: Boolean = false,                  // 是否下拉/主动刷新中
    val isLoadingMore: Boolean = false,                 // 是否正在加载更多
    val hasMore: Boolean = true,                        // 是否还有下一页
    val everSuccess: Boolean = false,                   // 曾经成功加载过
)
