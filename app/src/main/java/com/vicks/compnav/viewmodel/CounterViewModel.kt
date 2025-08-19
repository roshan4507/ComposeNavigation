package com.vicks.compnav.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    var counter = MutableLiveData<Int>(0)

    var error = MutableLiveData<String?>("")

    var increaseCounter = {
        counter.value = counter.value?.plus(1)
        error.value = null
    }

    var decreaseCounter = {
        counter.value?.let {
            if (it <= 0) {
                if (error.value == null) {
                    error.value = "Counter can not be less than 0"
                }
            } else {
                counter.value = counter.value?.minus(1)
            }
        }
    }
}