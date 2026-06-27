import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class ChatServiceTest {

    @Before
    fun clearBeforeTest() {
        ChatService.clear()
    }

    @Test
    fun createMessageCreatesChat() {

        ChatService.createMessage(
            userId = 10,
            senderId = 1,
            text = "Hello"
        )

        assertEquals(
            1,
            ChatService.getChats().size
        )
    }

    @Test
    fun createSeveralMessages() {

        ChatService.createMessage(10, 1, "Hello")
        ChatService.createMessage(10, 1, "How are you?")

        val chat = ChatService.getChats().first()

        assertEquals(
            2,
            chat.messages.size
        )
    }

    @Test
    fun getUnreadChatsCount() {

        ChatService.createMessage(10, 1, "Hello")
        ChatService.createMessage(20, 1, "World")

        assertEquals(
            2,
            ChatService.getUnreadChatsCount()
        )
    }

    @Test
    fun getMessagesMarksAsRead() {

        ChatService.createMessage(10, 1, "One")
        ChatService.createMessage(10, 1, "Two")

        ChatService.getMessages(10, 10)

        assertEquals(
            0,
            ChatService.getUnreadChatsCount()
        )
    }

    @Test
    fun getLastMessages() {

        ChatService.createMessage(10, 1, "First")
        ChatService.createMessage(20, 1, "Second")

        val result = ChatService.getLastMessages()

        assertEquals(
            listOf("First", "Second"),
            result
        )
    }

    @Test
    fun editMessageSuccess() {

        val message = ChatService.createMessage(
            10,
            1,
            "Old text"
        )

        val result = ChatService.editMessage(
            10,
            message.id,
            "New text"
        )

        assertTrue(result)

        val text = ChatService
            .getMessages(10, 1)
            .first()
            .text

        assertEquals(
            "New text",
            text
        )
    }

    @Test
    fun deleteMessageSuccess() {

        val message = ChatService.createMessage(
            10,
            1,
            "Hello"
        )

        val result = ChatService.deleteMessage(
            10,
            message.id
        )

        assertTrue(result)

        assertEquals(
            0,
            ChatService.getChats().size
        )
    }

    @Test
    fun deleteChatSuccess() {

        ChatService.createMessage(
            10,
            1,
            "Hello"
        )

        val result = ChatService.deleteChat(10)

        assertTrue(result)

        assertEquals(
            0,
            ChatService.getChats().size
        )
    }

    @Test(expected = ChatNotFoundException::class)
    fun getMessagesShouldThrowChatNotFound() {

        ChatService.getMessages(
            999,
            10
        )
    }

    @Test(expected = ChatNotFoundException::class)
    fun deleteChatShouldThrowChatNotFound() {

        ChatService.deleteChat(999)
    }

    @Test(expected = MessageNotFoundException::class)
    fun editMessageShouldThrowMessageNotFound() {

        ChatService.createMessage(
            10,
            1,
            "Hello"
        )

        ChatService.editMessage(
            10,
            999,
            "New"
        )
    }

    @Test(expected = MessageNotFoundException::class)
    fun deleteMessageShouldThrowMessageNotFound() {

        ChatService.createMessage(
            10,
            1,
            "Hello"
        )

        ChatService.deleteMessage(
            10,
            999
        )
    }
}
