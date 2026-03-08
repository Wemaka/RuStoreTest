package com.example.rustoretest

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.rustoretest.ui.theme.RuStoreTestTheme
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RuStoreTestTheme {
                val snackBarState = remember {
                    SnackbarHostState()
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        snackBarState
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        val textState = rememberTextFieldState("")
                        val text = textState.text.toString()

                        Column(
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            TextField(
                                value = text,
                                onValueChange = {
                                    textState.edit { replace(0, length, it) }
                                },
                                label = {
                                    Text("Edit text")
                                },
                                singleLine = true
                            )

                            Button(
                                onClick = {
                                    if (text.isBlank()) {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Введите текст",
                                            Toast.LENGTH_SHORT
                                        )
                                            .show()
                                        return@Button
                                    }

                                    val intent = Intent(
                                        this@MainActivity,
                                        SecondActivity::class.java
                                    )
                                    intent.putExtra("EXTRA_TEXT", text).also {
                                        startActivity(it)
                                    }
                                }
                            ) {
                                Text(
                                    text = "Открыть вторую Activity"
                                )
                            }

                            Button(
                                onClick = {
                                    if (text.isBlank()) {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Введите номер телефона",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        return@Button
                                    }

                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = "tel:$text".toUri()
                                    }

                                    startActivity(intent)
                                }
                            ) {
                                Text(
                                    text = "Позвонить другу"
                                )
                            }

                            Button(
                                onClick = {
                                    if (text.isBlank()) {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Введите текст",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        return@Button
                                    }

                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, text)
                                    }

                                    startActivity(intent)
                                }
                            ) {
                                Text(
                                    text = "Поделиться текстом"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}