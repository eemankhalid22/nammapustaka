package com.nammapustaka.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val author: String,
    val summary: String,
    val isHardcoded: Boolean = false,
    val addedDate: Long = System.currentTimeMillis()
)
