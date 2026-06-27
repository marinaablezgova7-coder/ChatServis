package org.example

data class Message(
    val id: Int,
    val senderId: Int,
    var text: String,
    var isRead: Boolean = false
)