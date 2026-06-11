package com.example.assignment

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NameBadgeGenerator() {

    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }

    var fontSize by rememberSaveable { mutableFloatStateOf(20f) }

    var badgeColor by rememberSaveable { mutableStateOf(Color.Black) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("First Name") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Last Name") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Font Size: ${fontSize.toInt()}")

        Slider(
            value = fontSize,
            onValueChange = { fontSize = it },
            valueRange = 0f..72f
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            ColorCircle(Color.Red) {
                badgeColor = Color.Red
            }

            ColorCircle(Color.Blue) {
                badgeColor = Color.Blue
            }

            ColorCircle(Color.Green) {
                badgeColor = Color.Green
            }

            ColorCircle(Color.Black) {
                badgeColor = Color.Black
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "$firstName $lastName",
                    color = badgeColor,
                    fontSize = fontSize.sp
                )
            }
        }
    }
}

@Composable
fun ColorCircle(
    color: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = CircleShape,
        modifier = Modifier.size(55.dp)
    ) {}
}