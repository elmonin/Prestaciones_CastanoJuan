package com.juan.prestaciones_castanojuan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.juan.prestaciones_castanojuan.ui.PrestacionesScreen
import com.juan.prestaciones_castanojuan.ui.theme.MatricesAppTheme
import com.juan.prestaciones_castanojuan.viewmodel.PrestacionesViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: PrestacionesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MatricesAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PrestacionesScreen(viewModel = viewModel)
                }
            }
        }
    }
}