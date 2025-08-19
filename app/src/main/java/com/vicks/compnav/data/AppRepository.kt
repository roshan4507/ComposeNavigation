package com.vicks.compnav.data

class AppRepository : Repository {

    private var studentList = mutableListOf<Student>(
        Student("John", 3, 1, 1),
        Student("Emma", 4, 2, 1),
        Student("Brad", 3, 3, 1),
        Student("Angelina", 4, 4, 1)
    )


    override fun setStudent(student: Student) {
        studentList.add(student)
    }

    override fun getStudent(rollNo: Int): Student {
        return studentList.find {
            it.rollNo == rollNo
        } ?: Student(name = "Not Found", 0, 0, 0)
    }
}