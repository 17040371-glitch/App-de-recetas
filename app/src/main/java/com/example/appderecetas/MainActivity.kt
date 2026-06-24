package com.example.appderecetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.appderecetas.ui.theme.AppDeRecetasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppDeRecetasTheme {
                // Vinculamos la navegación directa controlada por el ViewModel
                RecipeAppNavigation()
            }
        }
    }
}