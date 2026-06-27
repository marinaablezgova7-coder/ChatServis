package org.example

object ChatService {

    private var nextMessageId = 1

    private val chats = mutableListOf<Chat>()

    fun clear() {
        chats.clear()
        nextMessageId = 1
    }

    fun createMessage(
        userId: Int,
        senderId: Int,
        text: String
    ): Message {

        val chat = chats.find {
            it.userId == userId
        } ?: Chat(userId).also {
            chats.add(it)
        }

        val message = Message(
            id = nextMessageId++,
            senderId = senderId,
            text = text
        )

        chat.messages.add(message)

        return message
    }

    fun getUnreadChatsCount(): Int =
        chats.count { chat ->
            chat.messages.any { !it.isRead }
        }

    fun getChats(): List<Chat> =
        chats.toList()

    fun getLastMessages(): List<String> =
        chats.map { chat ->
            chat.messages.lastOrNull()?.text ?: "нет сообщений"
        }

    fun getMessages(
        userId: Int,
        count: Int
    ): List<Message> {

        val chat = chats.find {
            it.userId == userId
        } ?: throw ChatNotFoundException(
            "Chat with userId=$userId not found"
        )

        return chat.messages
            .takeLast(count)
            .onEach {
                it.isRead = true
            }
    }

    fun editMessage(
        userId: Int,
        messageId: Int,
        newText: String
    ): Boolean {

        val chat = chats.find {
            it.userId == userId
        } ?: throw ChatNotFoundException(
            "Chat with userId=$userId not found"
        )

        val message = chat.messages.find {
            it.id == messageId
        } ?: throw MessageNotFoundException(
            "Message $messageId not found"
        )

        message.text = newText

        return true
    }

    fun deleteMessage(
        userId: Int,
        messageId: Int
    ): Boolean {

        val chat = chats.find {
            it.userId == userId
        } ?: throw ChatNotFoundException(
            "Chat with userId=$userId not found"
        )

        val result = chat.messages.removeIf {
            it.id == messageId
        }

        if (!result) {
            throw MessageNotFoundException(
                "Message $messageId not found"
            )
        }

        if (chat.messages.isEmpty()) {
            chats.remove(chat)
        }

        return true
    }

    fun deleteChat(userId: Int): Boolean {

        val removed = chats.removeIf {
            it.userId == userId
        }

        if (!removed) {
            throw ChatNotFoundException(
                "Chat with userId=$userId not found"
            )
        }

        return true
    }
}
