package com.example.uniseller.ui.theme.screens.auth



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
fun LoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Centers content vertically
    ) {
        // 1. Logo Text "BET"
        Text(
            text = "BET",
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 64.sp,
            color = Color.Black,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(80.dp))

        // 2. Input Fields
        BetTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = "email"
        )

        Spacer(modifier = Modifier.height(16.dp))

        BetTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = "password"
        )

        // 3. Forgot Password Link
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Foggotn password? ",
                fontFamily = Poppins,
                fontSize = 12.sp,
                color = Color.Black
            )
            Text(
                text = "try something else",
                fontFamily = Poppins,
                fontSize = 12.sp,
                color = PrimaryRed,
                modifier = Modifier.clickable { /* Handle forgot pass */ }
            )
        }

        Spacer(modifier = Modifier.height(80.dp))

        // 4. Login Button
        BetButton(
            text = "Login",
            onClick = { /* Handle Login */ }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 5. Register Link
        Row {
            Text(
                text = "Dont have acc ya? ",
                fontFamily = Poppins,
                fontSize = 14.sp
            )
            Text(
                text = "Register Now!",
                fontFamily = Poppins,
                fontSize = 14.sp,
                color = PrimaryRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { /* Navigate to Register */ }
            )
        }
    }
}
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginScreen()
}