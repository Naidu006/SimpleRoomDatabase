package com.example.roomdtabase
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdtabase.ViewModel.StudentViewModel
import com.example.roomdtabase.ViewModel.StudentViewModelFactory
import com.example.roomdtabase.database.StudentDatabase
import com.example.roomdtabase.repo.StudentRepository


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = StudentDatabase.getDatabase(applicationContext).studentDao()
        val repository = StudentRepository(dao)
        val factory = StudentViewModelFactory(repository)

        setContent {
            val viewModel: StudentViewModel = viewModel(factory = factory)
            StudentScreen(viewModel)
        }
    }
}

@Composable
fun StudentScreen(viewModel: StudentViewModel) {
    val students by viewModel.students.collectAsState()

    var name by remember { mutableStateOf("") }
    var rollNo by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rollNo,
            onValueChange = { rollNo = it },
            label = { Text("Roll No") },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )

        Button(
            onClick = {
                if (name.isNotEmpty() && rollNo.isNotEmpty()) {
                    viewModel.insertStudent(name, rollNo)
                    name = ""
                    rollNo = ""
                }
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Add Student")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(students) { student ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    onClick = { viewModel.deleteStudent(student) }
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("ID: ${student.id}")
                        Text("Name: ${student.name}")
                        Text("Roll No: ${student.rollNo}")
                    }
                }
            }
        }
    }
}
