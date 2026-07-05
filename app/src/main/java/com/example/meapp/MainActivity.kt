package com.example.meapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable // Важный импорт!
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GuessNumberGame()
            }
        }
    }
}

@Composable
fun GuessNumberGame() {
    val secretNumber by rememberSaveable { mutableStateOf(Random.nextInt(0, 101)) }

    var userInput by remember { mutableStateOf("") }
    var hintText by remember { mutableStateOf("Попробуйте угадать число от 0 до 100!") }
    var isGuessed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isGuessed) {
            AsyncImage(
                model = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRkZd29FN6qqg6LDb_a55lNx0V9m7lVF7wZoeVx37oIlxoPAekWviKXC30&s=10",
                contentDescription = "Победа!",
                modifier = Modifier.size(250.dp)
            )
            Text(
                text = "Вы угадали число! - $secretNumber!",
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
        } else {
            Text(
                text = hintText,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        TextField(
            value = userInput,
            onValueChange = { newInput ->
                if (newInput.all { it.isDigit() }) {
                    userInput = newInput
                }
            },
            label = { Text("Введите число") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = !isGuessed
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val userNumber = userInput.toIntOrNull()
                if (userNumber != null) {
                    if (userNumber < secretNumber) {
                        hintText = "Введенное число меньше загаданного"
                    } else if (userNumber > secretNumber) {
                        hintText = "Введенное число больше загаданного"
                    } else {
                        isGuessed = true
                    }
                    userInput = ""
                }
            },
            enabled = userInput.isNotEmpty() && !isGuessed
        ) {
            Text("Проверить")
        }
    }
}