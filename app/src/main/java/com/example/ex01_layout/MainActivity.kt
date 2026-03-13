package com.example.ex01_layout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ex01_layout.ui.theme.EX01lAYOUTTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            EX01lAYOUTTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->

                    MainScreen(
                        userName = "Giovana",
                        modifier = Modifier.padding(paddingValues)
                    )

                }
            }
        }
    }
}

@Composable
fun MainScreen(userName: String, modifier: Modifier = Modifier) {

    Text(
        text = "Bem-vinda, $userName!",
        modifier = modifier
    )

}

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {

    EX01lAYOUTTheme {
        MainScreen("Usuário")
    }

}