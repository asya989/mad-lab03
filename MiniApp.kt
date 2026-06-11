package com.example.statelab

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.saveable.rememberSaveable
@Composable
fun TodoScreen() {

    var text by rememberSaveable {
        mutableStateOf("")
    }

    val items = remember {
        mutableStateListOf<String>()
    }

    TodoList(
        items = items,

        onAdd = {

            if (text.isNotBlank()) {
                items.add(text)
                text = ""
            }
        },

        onRemove = { item ->
            items.remove(item)
        },

        text = text,
        onTextChange = { text = it }
    )
}

@Composable
fun TodoList(
    items: List<String>,
    onAdd: () -> Unit,
    onRemove: (String) -> Unit,
    text: String,
    onTextChange: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row {

            OutlinedTextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = onAdd
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (items.isEmpty()) {

            Text("No tasks available")

        } else {

            items.forEach { item ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text(item)

                    Button(
                        onClick = {
                            onRemove(item)
                        }
                    ) {
                        Text("X")
                    }
                }
            }
        }
    }
}