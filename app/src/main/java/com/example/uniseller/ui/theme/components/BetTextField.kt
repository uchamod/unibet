package com.example.uniseller.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uniseller.R

// Setup the font family
val Poppins = FontFamily(
    Font(R.font.poppins_regular), // Ensure you added these files!
    Font(R.font.poppins_bold, androidx.compose.ui.text.font.FontWeight.Bold)
)

val PrimaryRed = Color(0xFFC23032) // The red color from your design

@Composable
fun BetTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                fontFamily = Poppins,
                color = Color.Gray
            )
        },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp), // Fully rounded corners
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PrimaryRed,
            unfocusedBorderColor = PrimaryRed, // Always red border as per design
            cursorColor = PrimaryRed,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        textStyle = TextStyle(
            fontFamily = Poppins,
            fontSize = 16.sp,
            color = Color.Black
        ),
        singleLine = true
    )
}