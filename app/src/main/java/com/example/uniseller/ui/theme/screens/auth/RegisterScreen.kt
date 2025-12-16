package com.example.uniseller.ui.theme.screens.auth

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uniseller.ui.theme.components.BetButton
import com.example.uniseller.ui.theme.components.BetTextField
import com.example.uniseller.ui.theme.components.Poppins
import com.example.uniseller.ui.theme.components.PrimaryRed

@Composable
fun RegisterScreen() {
    // State for all fields
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()), // Make it scrollable for smaller screens
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // 1. Logo
        Text(
            text = "BET",
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 64.sp,
            color = Color.Black,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        // 2. Camera Icon Placeholder
        Box(
            modifier = Modifier
                .size(100.dp)
                .border(1.dp, Color.LightGray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = "Upload Photo",
                tint = Color.LightGray,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // 3. Form Fields
        BetTextField(value = username, onValueChange = { username = it }, placeholder = "username")
        Spacer(modifier = Modifier.height(12.dp))

        BetTextField(value = email, onValueChange = { email = it }, placeholder = "email")
        Spacer(modifier = Modifier.height(12.dp))

        BetTextField(value = phone, onValueChange = { phone = it }, placeholder = "phone number")
        Spacer(modifier = Modifier.height(12.dp))

        BetTextField(value = password, onValueChange = { password = it }, placeholder = "password")
        Spacer(modifier = Modifier.height(12.dp))

        BetTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, placeholder = "confirm password")

        Spacer(modifier = Modifier.height(40.dp))

        // 4. Register Button
        BetButton(text = "Register", onClick = { /* Handle Register */ })

        Spacer(modifier = Modifier.height(16.dp))

        // 5. Login Link
        Row {
            Text(text = "Already have one? ", fontFamily = Poppins, fontSize = 14.sp)
            Text(
                text = "Login",
                fontFamily = Poppins,
                fontSize = 14.sp,
                color = PrimaryRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { /* Navigate to Login */ }
            )
        }

        Spacer(modifier = Modifier.height(20.dp)) // Extra padding at bottom
    }
}
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun RegisterPreviwe() {
    RegisterScreen()
}