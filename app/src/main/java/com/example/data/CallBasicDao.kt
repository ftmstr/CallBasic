package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CallBasicDao {
    @Query("SELECT * FROM trusted_contacts ORDER BY displayName ASC")
    fun observeContacts(): Flow<List<TrustedContactEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: TrustedContactEntity): Long

    @Update
    suspend fun updateContact(contact: TrustedContactEntity)

    @Delete
    suspend fun deleteContact(contact: TrustedContactEntity)

    @Query("DELETE FROM trusted_contacts")
    suspend fun deleteAllContacts()

    @Query("SELECT * FROM guardian_events ORDER BY timestampMillis DESC LIMIT 100")
    fun observeEvents(): Flow<List<GuardianEventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: GuardianEventEntity): Long

    @Query("DELETE FROM guardian_events")
    suspend fun deleteAllEvents()
}
