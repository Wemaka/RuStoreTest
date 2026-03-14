package com.example.rustoretest.presentation.applist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rustoretest.domain.appdetails.Category
import com.example.rustoretest.domain.applist.AppListItem
import com.example.rustoretest.presentation.theme.RuStoreTestTheme

@Composable
fun AppListContent(
    content: List<AppListItem>,
    onAppClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onLogoClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.primary)
            .statusBarsPadding()
    ) {
        TopBar(
            modifier = Modifier
                .padding(vertical = 20.dp, horizontal = 16.dp),
            onLogoClick = onLogoClick
        )

        AppLazyList(
            content = content,
            onAppClick = onAppClick,
            contentPadding = PaddingValues(16.dp)
        )
    }
}

@Preview
@Composable
private fun Preview() {
    RuStoreTestTheme {
        AppListContent(
            content = List(10) {
                AppListItem(
                    id = it.toString(),
                    name = "App name",
                    description = "vk dev",
                    category = Category.APP,
                    iconUrl = ""
                )
            },
            onAppClick = {},
            onLogoClick = {}
        )
    }
}
