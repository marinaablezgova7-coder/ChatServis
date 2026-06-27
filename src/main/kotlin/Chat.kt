package org.example

data class Chat(
    val userId: Int,
    val messages: MutableList<Message> = mutableListOf()
)
