package com.example.rustoretest.presentation.applist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.rustoretest.R
import com.example.rustoretest.presentation.appdetails.AppDetailsLoading
import com.example.rustoretest.presentation.util.Screen

@Composable
fun AppListScreen(
    navController: NavHostController
) {
    val viewModel = hiltViewModel<AppListViewModel>()
    val state by viewModel.state.collectAsState()

    Scaffold() { innerPadding ->
        when (val currentState = state) {
            AppListState.Error -> {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = stringResource(R.string.app_details_error),
                        fontStyle = MaterialTheme.typography.headlineMedium.fontStyle,
                    )
                }
            }

            AppListState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            is AppListState.Content -> {
                AppListContent(
                    content = currentState.appList,
                    onAppClick = {
                        navController.navigate("${Screen.AppDetail.route}/$it")
                    },
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
        }
    }
}