package com.kukuh.post5

import androidx.room.Entity
import androidx.room.PrimaryKey

// 🧱 Data 1 postingan
@Entity(tableName = "tb_post")
data class PostEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val caption: String,
    val imageUri: String // lokasi gambar dari galeri
)
