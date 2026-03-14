package com.example.rustoretest.presentation.applist

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.SubcomposeAsyncImage
import com.example.rustoretest.domain.appdetails.Category
import com.example.rustoretest.domain.appdetails.toDisplayName
import com.example.rustoretest.domain.applist.AppListItem
import com.example.rustoretest.presentation.theme.RuStoreTestTheme

@Composable
fun AppListItem(
    app: AppListItem,
    modifier: Modifier = Modifier,
    iconSize: Dp = 68.dp,
    shape: Shape = RoundedCornerShape(16.dp)
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SubcomposeAsyncImage(
            model = app.iconUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            error = {
                Box(
                    modifier = Modifier
                        .size(iconSize)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = shape
                        )
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = shape
                        )
                )
            },
            modifier = Modifier
                .size(iconSize)
                .clip(shape),
        )

        Column(
            modifier = Modifier
                .height(iconSize),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = app.name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )

            Text(
                text = app.description,
                color = MaterialTheme.colorScheme.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )

            Text(
                text = app.category.toDisplayName(),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    RuStoreTestTheme() {
        AppListItem(
            app = AppListItem(
                id = "1",
                name = "App very",
                description = "description",
                category = Category.APP,
                iconUrl = ""
            )
        )
    }
}
