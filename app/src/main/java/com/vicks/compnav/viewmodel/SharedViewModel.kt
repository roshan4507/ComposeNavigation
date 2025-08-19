package com.vicks.compnav.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.vicks.compnav.data.AppRepository
import com.vicks.compnav.data.Student

class SharedViewModel(appRepository: AppRepository) : ViewModel() {

    val student = MutableLiveData<Student>()

    val rollNo = MutableLiveData<Int>()

    private val repository by lazy {
        appRepository
    }

    fun getStudent(): Student {
        return repository.getStudent(rollNo.value ?: 0)
    }

    fun setStudent(student: Student){
        repository.setStudent(student)
    }
}