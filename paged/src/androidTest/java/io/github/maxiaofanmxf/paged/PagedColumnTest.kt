package io.github.maxiaofanmxf.paged

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.collections.immutable.toImmutableList
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PagedColumnTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun pagedColumn_displaysItems() {
        composeRule.setContent {
            PagedColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("paged_column"),
                key = { it },
                state = PagedState(
                    items = listOf("Alpha", "Beta").toImmutableList(),
                    everSuccess = true,
                    hasMore = false,
                ),
                onLoadMore = {},
            ) { item ->
                Text(text = item)
            }
        }

        composeRule.onNodeWithTag("paged_column").assertIsDisplayed()
        composeRule.onNodeWithText("Alpha").assertIsDisplayed()
        composeRule.onNodeWithText("Beta").assertIsDisplayed()
    }
}
