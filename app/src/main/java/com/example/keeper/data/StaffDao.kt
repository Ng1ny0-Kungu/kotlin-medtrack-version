package com.example.keeper.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface StaffDao {
    @Insert
    suspend fun insertStaff(staff: Staff)

    @Query("SELECT * FROM staff WHERE username = :username AND password = :password LIMIT 1")
    suspend fun authenticate(username: String, password: String): Staff?

    @Query("SELECT * FROM staff")
    suspend fun getAllStaff(): List<Staff>
}
