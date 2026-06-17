package com.example.myapplication.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "publications")
data class PublicationEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "content") val content: String,
    @ColumnInfo(name = "isAnonymous") val isAnonymous: Boolean,
    @ColumnInfo(name = "authorId") val authorId: Int?,
    @ColumnInfo(name = "authorName") val authorName: String?,
    @ColumnInfo(name = "createdAt") val createdAt: String
)
