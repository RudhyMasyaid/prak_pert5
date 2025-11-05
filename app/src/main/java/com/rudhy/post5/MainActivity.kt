package com.rudhy.post5

import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import android.widget.Toast
import android.view.LayoutInflater
import androidx.activity.result.contract.ActivityResultContracts
import com.rudhy.post5.HlAdapter
import com.rudhy.post5.TlItem
import com.rudhy.post5.databinding.DialogAddEditPostBinding
import com.rudhy.post5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var tlAdapter: TlAdapter
    private lateinit var hlAdapter: HlAdapter
    private lateinit var tlList: MutableList<TlItem>
    private lateinit var binding: ActivityMainBinding
    private var imagePreview: android.widget.ImageView? = null
    private var selectedImageUri: Uri? = null

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            imagePreview?.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tlList = mutableListOf(
            TlItem("Rudhy", R.drawable.model02, R.drawable.model01, "holahola "),
            TlItem("Masyaid", R.drawable.model03, R.drawable.ml, "kunfayakun "),
            TlItem("Gianteng", R.drawable.barca, R.drawable.bahlil, "haihai")
        )

        val hlList = listOf(
            ItemHl("Rudhy", R.drawable.model02),
            ItemHl("Masyaid", R.drawable.model01),
            ItemHl("king", R.drawable.model03),
            ItemHl("siapaya", R.drawable.bahlil),
            ItemHl("Hahahahha", R.drawable.ml)
        )

        tlAdapter = TlAdapter(tlList,
            onEdit = { post -> showEditDialog(post) },
            onDelete = { post ->
                val index = tlList.indexOf(post)
                if (index != -1) {
                    tlList.removeAt(index)
                    tlAdapter.notifyItemRemoved(index)
                    Toast.makeText(this, "Hapus ${post.username}", Toast.LENGTH_SHORT).show()
                }
            }
        )

        hlAdapter = HlAdapter(hlList)

        binding.apply {
            recyclerViewTl.adapter = tlAdapter
            recyclerViewTl.layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.VERTICAL, false)

            recyclerViewHl.adapter = hlAdapter
            recyclerViewHl.layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)

            btnAddPost.setOnClickListener { showAddDialog() }
        }
    }

    private fun showAddDialog() {
        val addBinding = DialogAddEditPostBinding.inflate(LayoutInflater.from(this))
        imagePreview = addBinding.imagePreview
        selectedImageUri = null

        val dialog = AlertDialog.Builder(this)
            .setTitle("Tambah Post Baru")
            .setView(addBinding.root)
            .create()

        addBinding.apply {
            imagePreview.setImageResource(R.drawable.bahlil)
            btnSelectImage.setOnClickListener {
                galleryLauncher.launch("image/*")
            }
            btnSavePost.setOnClickListener {
                val username = inputUsername.text.toString().trim()
                val caption = inputCaption.text.toString().trim()

                if (username.isNotEmpty() && caption.isNotEmpty()) {
                    val newPost = TlItem(
                        username = username,
                        profileImage = R.drawable.model02,
                        postImage = R.drawable.bahlil,
                        caption = caption,
                        postImageUri = selectedImageUri
                    )
                    tlList.add(0, newPost)
                    tlAdapter.notifyItemInserted(0)
                    binding.recyclerViewTl.scrollToPosition(0)
                    dialog.dismiss()
                } else {
                    Toast.makeText(this@MainActivity, "Isi semua kolom terlebih dahulu!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        dialog.show()
    }

    private fun showEditDialog(post: TlItem) {
        val editBinding = DialogAddEditPostBinding.inflate(LayoutInflater.from(this))
        imagePreview = editBinding.imagePreview
        editBinding.inputUsername.setText(post.username)
        editBinding.inputCaption.setText(post.caption)

        if (post.postImageUri != null) {
            imagePreview?.setImageURI(post.postImageUri)
        } else {
            imagePreview?.setImageResource(post.postImage)
        }

        selectedImageUri = null

        val dialog = AlertDialog.Builder(this)
            .setTitle("Edit Post")
            .setView(editBinding.root)
            .create()

        editBinding.apply {
            btnSelectImage.setOnClickListener {
                galleryLauncher.launch("image/*")
            }
            btnSavePost.setOnClickListener {
                val newUsername = inputUsername.text.toString().trim()
                val newCaption = inputCaption.text.toString().trim()

                if (newUsername.isNotEmpty() && newCaption.isNotEmpty()) {
                    val index = tlList.indexOf(post)
                    if (index != -1) {
                        tlList[index] = post.copy(
                            username = newUsername,
                            caption = newCaption,
                            postImageUri = selectedImageUri ?: post.postImageUri
                        )
                        tlAdapter.notifyItemChanged(index)
                        dialog.dismiss()
                        Toast.makeText(this@MainActivity, "Post diperbarui", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Isi semua kolom terlebih dahulu!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        dialog.show()
    }
}