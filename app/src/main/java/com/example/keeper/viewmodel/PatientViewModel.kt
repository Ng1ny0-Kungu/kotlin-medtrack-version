package com.example.keeper.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.keeper.data.AppDatabase
import com.example.keeper.data.Patient
import kotlinx.coroutines.launch

class PatientViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).patientDao()
    val allPatients = dao.getAllPatients()

    fun addPatient(patient: Patient) {
        viewModelScope.launch {
            dao.insertPatient(patient)
        }
    }
}
