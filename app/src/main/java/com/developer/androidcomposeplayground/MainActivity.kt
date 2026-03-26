package com.developer.androidcomposeplayground

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.developer.androidcomposeplayground.jetpackcompose.ModifierExample
import com.developer.androidcomposeplayground.jetpackcompose.SnackBarExample
import com.developer.androidcomposeplayground.jetpackcompose.StateManagementExample
import com.developer.androidcomposeplayground.jetpackcompose.ToastExample
import com.developer.androidcomposeplayground.ui.theme.JetComposeMissionAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetComposeMissionAndroidTheme {
                ModifierExample()
            }
        }
    }
}

