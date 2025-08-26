package com.example.roomdtabase.repo

import com.example.roomdtabase.da.Student
import com.example.roomdtabase.database.StudentDao
import kotlinx.coroutines.flow.Flow

class StudentRepository(private val dao: StudentDao) {
    val allStudents: Flow<List<Student>> = dao.getAllStudents()

    suspend fun insert(student: Student) = dao.insertStudent(student)
    suspend fun delete(student: Student) = dao.deleteStudent(student)
}