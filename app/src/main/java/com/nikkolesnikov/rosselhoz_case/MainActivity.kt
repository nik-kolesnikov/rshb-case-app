package com.nikkolesnikov.rosselhoz_case

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nikkolesnikov.rosselhoz_case.feature.nav.RootComposable
import com.nikkolesnikov.rosselhoz_case.feature.ui.theme.RSHB_CaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RSHB_CaseTheme {
                RootComposable()
            }
        }
    }
}