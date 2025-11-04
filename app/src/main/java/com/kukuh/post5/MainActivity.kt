package com.kukuh.post5

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// ✅ Tambahkan import ini
import com.kukuh.post5.StoryEntity
import com.kukuh.post5.StoryAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var rvStory: RecyclerView
    private lateinit var rvPost: RecyclerView
    private lateinit var btnAdd: ImageButton
    private lateinit var db: AppDatabase
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)

        rvStory = findViewById(R.id.rvStory)
        rvPost = findViewById(R.id.rvPost)
        btnAdd = findViewById(R.id.btnAdd)

        // 🔹 Atur story horizontal
        rvStory.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        storyAdapter = StoryAdapter(getDummyStories())
        rvStory.adapter = storyAdapter

        // 🔹 Load postingan
        loadPosts()

        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddPostActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadPosts()
    }

    private fun loadPosts() {
        CoroutineScope(Dispatchers.IO).launch {
            val listPost = db.postDao().getAllPosts()
            runOnUiThread {
                postAdapter = PostAdapter(listPost.toMutableList(), db) {
                    loadPosts()
                }
                rvPost.layoutManager = LinearLayoutManager(this@MainActivity)
                rvPost.adapter = postAdapter
            }
        }
    }

    private fun getDummyStories(): List<StoryEntity> {
        return listOf(
            StoryEntity("Kukuh", R.drawable.ic_avatar),
            StoryEntity("Dewi", R.drawable.ic_avatar),
            StoryEntity("Budi", R.drawable.ic_avatar),
            StoryEntity("Sinta", R.drawable.ic_avatar),
            StoryEntity("Rian", R.drawable.ic_avatar),
            StoryEntity("Rahmad", R.drawable.ic_avatar)
        )
    }
}
