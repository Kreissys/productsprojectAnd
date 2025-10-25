package com.example.productosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.productosapp.ui.ScreenProducts
import com.example.productosapp.ui.theme.ProductosAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProductosAppTheme {
                ScreenProducts()
            }
        }
    }
}
