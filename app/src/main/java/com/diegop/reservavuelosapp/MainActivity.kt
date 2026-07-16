package com.diegop.reservavuelosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.diegop.reservavuelosapp.ViewModel.VuelosViewModel
import com.diegop.reservavuelosapp.Vista.AppNavigation
import com.diegop.reservavuelosapp.ui.theme.ReservaVuelosAppTheme

class MainActivity : ComponentActivity() {

    private val vuelosViewModel: VuelosViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReservaVuelosAppTheme {
                AppNavigation(viewModel = vuelosViewModel)
            }
        }
    }
}