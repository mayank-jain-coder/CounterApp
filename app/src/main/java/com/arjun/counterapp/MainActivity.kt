package com.arjun.counterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CounterApp()
        }
    }
}

@Composable
fun CounterApp() {
    var count by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Count: $count", fontSize = 32.sp)
        Spacer(modifier = Modifier.height(20.dp))
        Row {
            Button(onClick = { count++ }) {
                Text("Increment")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = { count-- }) {
                Text("Decrement")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = {
                count = 0
                Toast.makeText(context, "Counter Reset!", Toast.LENGTH_SHORT).show()
            }) {
                Text("Reset")
            }
        }
    }
}