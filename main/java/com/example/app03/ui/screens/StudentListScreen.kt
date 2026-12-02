package com.example.app03.ui.screens

import android.widget.Toast
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app03.data.Student
import com.example.app03.ui.composables.MyButton
import com.example.app03.ui.composables.MyText

@Composable
fun StudentListScreen(studentList: MutableList<Student>,onNavigateAdd:()->Unit,onNavigateDetails:(Student)->Unit) {
    val context = LocalContext.current
    Column(Modifier.padding(16.dp)) {
        MyButton("Add Student", onClick = onNavigateAdd)
        LazyColumn(Modifier.padding(top = 10.dp)) {
                items(studentList){ student ->
                    var expanded by remember { mutableStateOf(false) }
                    Column(Modifier.padding(vertical = 4.dp).combinedClickable(true,
                        onClick = {
                            Toast.makeText(context,"selected - ${student.name}", Toast.LENGTH_SHORT).show()
                            onNavigateDetails(student)
                        },
                        onLongClick = {expanded=true})) {
                        MyText("Rollno : ${student.rollno}")
                        MyText("Name : ${student.name}")
                        DropdownMenu(expanded,{expanded=false}) {
                            DropdownMenuItem({ Text("delete") }, onClick = {
                               studentList.remove(student)
                                Toast.makeText(context,"student deleted", Toast.LENGTH_SHORT).show()
                            })
                        }
                    }
                    HorizontalDivider(thickness = 1.dp)
                }
        }
    }
}