package com.example.a1task

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {

    val counter1 = remember { mutableStateOf(0) }
    val counter2 = remember { mutableStateOf(0) }
    val counter3 = remember { mutableStateOf(0) }

    val lastCliked = remember { mutableStateOf("нет") }

    Column(modifier = Modifier.padding(16.dp)) {

        Row {
            Text("C1: ${counter1.value}  ")
            Text("C2: ${counter2.value}  ")
            Text("C3: ${counter3.value}")
        }

        Row(modifier = Modifier.padding(top = 8.dp)) {

            Button(onClick = {
                counter1.value++
                lastCliked.value = "Button 1"
            }) {
                Text("Button 1")
            }

            Button(onClick = {
                counter2.value++
                lastCliked.value = "Button 2"
            }) {
                Text("Button 2")
            }

            Button(onClick = {
                counter3.value++
                lastCliked.value = "Button 3"
            }) {
                Text("Button 3")
            }
        }

        Text(
            "Last clicked: ${lastCliked.value}",
            modifier = Modifier.padding(top = 10.dp)
        )
    }
}
