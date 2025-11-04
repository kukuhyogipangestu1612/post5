package com.kukuh.post5

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PostAdapter(
    private val listPost: MutableList<PostEntity>,
    private val db: AppDatabase,
    private val onUpdate: () -> Unit // fungsi untuk refresh list
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProfil: ImageView = view.findViewById(R.id.imgProfilPost)
        val txtNama: TextView = view.findViewById(R.id.txtNamaPost)
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
        val txtCaption: TextView = view.findViewById(R.id.txtCaptionPost)
        val btnHapus: ImageView = view.findViewById(R.id.btnHapusPost)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = listPost[position]
        holder.txtNama.text = post.nama
        holder.txtCaption.text = post.caption
        holder.imgProfil.setImageResource(R.drawable.ic_avatar)

        // Menampilkan gambar dari galeri (URI)
        Glide.with(holder.itemView.context)
            .load(Uri.parse(post.imageUri))
            .into(holder.imgPost)

        // Tombol hapus postingan
        holder.btnHapus.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                db.postDao().deletePost(post)
                onUpdate()
            }
        }
    }

    override fun getItemCount(): Int = listPost.size
}
