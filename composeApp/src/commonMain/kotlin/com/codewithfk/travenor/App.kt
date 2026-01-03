package com.codewithfk.travenor

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.codewithfk.data.datasource.CacheDataSource
import com.codewithfk.presentation.feature.app.AppViewModel
import com.codewithfk.travenor.navigation.TrevnorNavRoot
import com.codewithfk.travenor.ui.listing.HomeListingScreen
import com.codewithfk.travenor.ui.signin.LoginScreen
import com.codewithfk.travenor.ui.signup.SignUpScreen
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(viewModel: AppViewModel = koinViewModel()) {
    MaterialTheme {
        val uiSource = viewModel.state.collectAsState()
        if (!uiSource.value.isLoading) {
            TrevnorNavRoot(uiSource.value.authToken)
        } else {
            CircularProgressIndicator()
        }
    }
}

