package io.github.maxiaofanmxf.paged.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import io.github.maxiaofanmxf.paged.PagedColumn
import io.github.maxiaofanmxf.paged.PagedGrid
import io.github.maxiaofanmxf.paged.PagedState
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PagedColumnDemo(onBack: () -> Unit) {
    val pager = rememberFakePager(pageSize = 20)
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("PagedColumn") },
            navigationIcon = {
                TextButton(onClick = onBack) { Text("Back") }
            },
        )
        PagedColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("paged_column"),
            key = { it },
            state = pager.state,
            onLoadMore = pager::loadMore,
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) { item ->
            Text(
                text = item,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(16.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PagedGridDemo(onBack: () -> Unit) {
    val pager = rememberFakePager(pageSize = 24)
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("PagedGrid") },
            navigationIcon = {
                TextButton(onClick = onBack) { Text("Back") }
            },
        )
        PagedGrid(
            modifier = Modifier
                .fillMaxSize()
                .testTag("paged_grid"),
            key = { it },
            state = pager.state,
            columns = GridCells.Fixed(2),
            onLoadMore = pager::loadMore,
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) { item ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(12.dp),
            ) {
                Text(text = item)
            }
        }
    }
}

private class FakePager(
    private val pageSize: Int,
    private val maxPages: Int,
    private val launch: (suspend () -> Unit) -> Unit,
) {
    var state by mutableStateOf(PagedState<String>(isFirstLoading = true))
        private set

    private var page by mutableIntStateOf(0)
    private var loading = false

    fun bootstrap() {
        if (state.items.isEmpty() && state.isFirstLoading) {
            loadMore()
        }
    }

    fun loadMore() {
        if (loading) return
        if (state.everSuccess && !state.hasMore) return
        if (state.isLoadingMore || (state.isFirstLoading && state.items.isNotEmpty())) return

        loading = true
        launch {
            val first = state.items.isEmpty()
            state = if (first) {
                state.copy(isFirstLoading = true, isLoadingMore = false)
            } else {
                state.copy(isLoadingMore = true)
            }
            delay(500)
            page += 1
            val start = (page - 1) * pageSize + 1
            val end = page * pageSize
            val next = (start..end).map { "Item $it" }
            state = state.copy(
                items = (state.items + next).toImmutableList(),
                isFirstLoading = false,
                isLoadingMore = false,
                hasMore = page < maxPages,
                everSuccess = true,
            )
            loading = false
        }
    }
}

@Composable
private fun rememberFakePager(
    pageSize: Int,
    maxPages: Int = 4,
): FakePager {
    val scope = rememberCoroutineScope()
    val pager = remember(pageSize, maxPages) {
        FakePager(
            pageSize = pageSize,
            maxPages = maxPages,
            launch = { block -> scope.launch { block() } },
        )
    }
    LaunchedEffect(pager) {
        pager.bootstrap()
    }
    return pager
}
