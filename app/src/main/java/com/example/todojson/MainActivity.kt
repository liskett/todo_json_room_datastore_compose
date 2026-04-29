package com.example.todojson

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.todojson.navigation.AppNavigation
import com.example.todojson.presentation.theme.TodojsonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodojsonTheme {
                AppNavigation()
            }
        }
    }
}