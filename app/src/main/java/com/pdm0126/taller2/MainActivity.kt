package com.pdm0126.taller2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.pdm0126.taller2.ui.theme.Taller2Theme
import com.pdm0126.taller2.ui.navigation.NavGraph


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Taller2Theme {
                NavGraph()
            }
        }
    }
}