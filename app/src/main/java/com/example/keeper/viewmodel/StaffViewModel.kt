package com.example.keeper.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.keeper.data.AppDatabase
import com.example.keeper.data.Staff
import kotlinx.coroutines.launch

class StaffViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).staffDao()

    fun addStaff(staff: Staff) {
        viewModelScope.launch {
            dao.insertStaff(staff)
        }
    }

    suspend fun authenticate(username: String, password: String): Staff? {
        return dao.authenticate(username, password)
    }
}
