package com.example.mycard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.tooling.preview.Preview
import com.example.mycard.ui.theme.MyCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCardTheme {
                Column() {
                    Text("hello IIE RC")
                    Text("Choose one option below")

                    Row {
                        Button(
                            onClick = {

                            }
                        ) {
                            Text("Opt 1")
                        }
                        Button(
                            onClick = {

                            }
                        ) {
                            Text("Opt 2")
                        }
                    }

                    Row {
                        Button(
                            onClick = {

                            }
                        ) {
                            Text("Opt 3")
                        }
                        Button(onClick = {}) {
                            Text("Opt 4")
                        }
                    }

                    Row {
                        Button(
                            onClick = {

                            }
                        ) {
                            Text("Opt 5")
                        }
                        Button(
                            onClick = {

                            }
                        ) {
                            Text("Opt 6")
                        }
                    }
                }
            }
        }
    }
}
