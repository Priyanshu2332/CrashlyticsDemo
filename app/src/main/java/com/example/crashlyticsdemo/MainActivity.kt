package com.example.crashlyticsdemo

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.crashlyticsdemo.ui.theme.CrashlyticsDemoTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.crashlyticsdemo.ui.compose.CrashlyticsScreen
import com.example.crashlyticsdemo.viewmodel.CrashlyticsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            CrashlyticsDemoTheme {

                val crashlyticsViewModel: CrashlyticsViewModel = viewModel()

                CrashlyticsScreen(
                    viewModel = crashlyticsViewModel
                )
            }
        }
    }
}
