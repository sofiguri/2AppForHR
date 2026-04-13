package com.example.appforhr.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.appforhr.data.entity.TrainingEntity
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow
@Dao
interface TrainingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(training: TrainingEntity)

    @Query("SELECT * FROM training WHERE employeeId = :employeeId")
    fun getTrainings(employeeId: Int): Flow<List<TrainingEntity>>


}