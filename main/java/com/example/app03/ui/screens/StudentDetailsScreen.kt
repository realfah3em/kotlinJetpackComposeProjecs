package com.example.app03.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app03.data.Student
import com.example.app03.ui.composables.MyButton
import com.example.app03.ui.composables.MyText

@Composable
fun StudentDetailsScreen(student: Student, onNavigate:()->Unit) {
    Column(Modifier.padding(16.dp)) {
        MyText("Rollno : ${student.rollno} ")
        MyText("Name : ${student.name}")
        MyText("Marks : ${student.marks}")
        MyButton("Go Back", Modifier.padding(top = 10.dp), onNavigate)
    }
}