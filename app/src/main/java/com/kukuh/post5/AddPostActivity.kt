package com.kukuh.post5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddPostActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etCaption: EditText
    private lateinit var imgPreview: ImageView
    private lateinit var btnPilihGambar: Button
    private lateinit var btnSimpan: Button

    private var selectedImageUri: Uri? = null
    private lateinit var db: AppDatabase

    // Untuk ambil gambar dari galeri
    private val getImage =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                selectedImageUri = result.data?.data
                imgPreview.setImageURI(selectedImageUri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        db = AppDatabase.getDatabase(this)

        // Inisialisasi komponen
        etNama = findViewById(R.id.etNama)
        etCaption = findViewById(R.id.etCaption)
        imgPreview = findViewById(R.id.imgPreview)
        btnPilihGambar = findViewById(R.id.btnPilihGambar)
        btnSimpan = findViewById(R.id.btnSimpan)

        // Tombol pilih gambar
        btnPilihGambar.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            getImage.launch(intent)
        }

        // Tombol simpan postingan
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val caption = etCaption.text.toString()

            if (nama.isNotEmpty() && caption.isNotEmpty() && selectedImageUri != null) {
                val post = PostEntity(
                    nama = nama,
                    caption = caption,
                    imageUri = selectedImageUri.toString()
                )

                CoroutineScope(Dispatchers.IO).launch {
                    db.postDao().insertPost(post)
                    finish() // Kembali ke MainActivity
                }
            }
        }
    }
}
