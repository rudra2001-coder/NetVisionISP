package com.rudra.netvisionisp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.rudra.netvisionisp.ui.MainScreen
import com.rudra.netvisionisp.ui.MainViewModel
import com.rudra.netvisionisp.ui.theme.NetVisionISPTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NetVisionISPTheme {
                MainScreen(viewModel)
            }
        }
    }
}
