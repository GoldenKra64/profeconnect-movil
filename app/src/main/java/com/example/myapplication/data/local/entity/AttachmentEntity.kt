package com.example.myapplication.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "attachments",
    foreignKeys = [
        ForeignKey(
            entity = PublicationEntity::class,
            parentColumns = ["id"],
            childColumns = ["postId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("postId")]
)
data class AttachmentEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "postId") val postId: Int,
    @ColumnInfo(name = "filename") val filename: String,
    @ColumnInfo(name = "mimeType") val mimeType: String,
    @ColumnInfo(name = "path") val path: String,
    @ColumnInfo(name = "type") val type: String // "IMAGE" o "DOCUMENT"
)
