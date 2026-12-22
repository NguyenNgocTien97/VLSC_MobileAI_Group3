package com.vlsc.group3.aicvscorer.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CvResultDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(result: CvResultEntity): Long

    @Query("SELECT * FROM cv_results ORDER BY createdAt DESC")
    fun getAllResults(): Flow<List<CvResultEntity>>

    @Query("SELECT * FROM cv_results WHERE id = :id")
    suspend fun getResultById(id: Int): CvResultEntity?

    @Delete
    suspend fun delete(result: CvResultEntity)
}
