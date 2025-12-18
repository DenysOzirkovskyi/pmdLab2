package com.example.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab2.ui.theme.Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    // список айтемів
    val itemList = remember { mutableStateListOf<Item>() }

    // значення полів
    var idText by remember { mutableStateOf("") }
    var nameText by remember { mutableStateOf("") }
    var descText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFFF0F0F0))
    ) {
        Text(
            text = "📝 ToDo Список",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // список елементів
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.White)
                .padding(8.dp)
        ) {
            items(itemList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFDFF6FF))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFF2196F3)
                        )

                        Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                            Text("ID: ${item.id}", fontWeight = FontWeight.Bold)
                            Text(item.name)
                            Text(item.description, color = Color.DarkGray, fontSize = MaterialTheme.typography.bodySmall.fontSize)
                        }

                        IconButton(onClick = { itemList.remove(item) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Видалити",
                                tint = Color.Red
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // поля для введення даних
        TextField(
            value = idText,
            onValueChange = { idText = it },
            label = { Text("ID") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = nameText,
            onValueChange = { nameText = it },
            label = { Text("Назва задачі") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = descText,
            onValueChange = { descText = it },
            label = { Text("Опис") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (idText.isNotBlank() && nameText.isNotBlank()) {
                    itemList.add(Item(idText, nameText, descText))
                    idText = ""
                    nameText = ""
                    descText = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Додати")
        }
    }
}

// дата-клас для елемента списку
data class Item(val id: String, val name: String, val description: String)

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    Lab2Theme {
        MainScreen()
    }
}
