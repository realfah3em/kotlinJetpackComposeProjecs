package com.example.app03.ui.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyTextField(state: TextFieldState, label:String, keyBoardType: KeyboardType, modifier: Modifier= Modifier){
    TextField(state,
        modifier.fillMaxWidth().padding(5.dp),
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyBoardType)
        )
}

@Composable
fun MyButton(text: String,modifier: Modifier= Modifier,onClick:()-> Unit){
    Button(onClick,modifier.fillMaxWidth()) {Text(text) }
}

@Composable
fun MyText(text: String){
    Text(text, Modifier.fillMaxWidth(), fontSize = 25.sp, fontWeight = FontWeight.Medium, lineHeight = 35.sp)
}