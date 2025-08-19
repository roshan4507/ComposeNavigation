package com.vicks.compnav.data

interface Repository {
    fun setStudent(student: Student)
    fun getStudent(rollNo: Int): Student
}