package com.rudhy.post5

import android.net.Uri

data class TlItem(
    val username: String,
    val profileImage: Int,
    val postImage: Int,
    val caption: String,
    val postImageUri: Uri? = null
)