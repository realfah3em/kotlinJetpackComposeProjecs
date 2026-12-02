package com.example.app03.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app03.data.Student
import com.example.app03.ui.composables.MyButton
import com.example.app03.ui.composables.MyTextField

@Composable
fun StudentAddScreen(onNavigate:(Student)->Unit) {
    var rollno = rememberTextFieldState("")
    var name = rememberTextFieldState("")
    var marks = rememberTextFieldState("")
    Column(Modifier.padding(16.dp)) {
        MyTextField(rollno,"Rollno", KeyboardType.Number)
        MyTextField(name,"Name", KeyboardType.Text)
        MyTextField(marks,"Marks", KeyboardType.Number)
        MyButton("save", Modifier.padding(top = 10.dp)) {
            val student = Student(
                rollno.text.toString().toInt(),
                name.text.toString(),
                marks.text.toString().toDouble()
            )
            onNavigate(student)
        }
    }
}