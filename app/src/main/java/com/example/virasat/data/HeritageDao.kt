package com.example.virasat.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HeritageDao {
    @Query("SELECT * FROM heritage_sites")
    fun getAllSites(): Flow<List<HeritageSite>>

    @Query("SELECT * FROM heritage_sites WHERE id = :id")
    suspend fun getSiteById(id: String): HeritageSite?

    @Query("SELECT * FROM heritage_sites WHERE qrCodeId = :qrId")
    suspend fun getSiteByQrCode(qrId: String): HeritageSite?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSites(sites: List<HeritageSite>): List<Long>

    @Query("UPDATE heritage_sites SET isVisited = 1 WHERE id = :id")
    suspend fun markAsVisited(id: String): Int
}
