package com.sargam.crashlyticssample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.sargam.crashlyticssample.ui.CrashTestScreen
import com.sargam.crashlyticssample.ui.CrashViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: CrashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold { innerPadding ->
                    CrashTestScreen(
                        status = viewModel.status,
                        onFatalClick = viewModel::generateFatalCrash,
                        onNonFatalClick = viewModel::generateNonFatalException,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
