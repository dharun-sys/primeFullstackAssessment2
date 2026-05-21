package model;

import java.util.List;

public abstract class Chat {
    protected String chatId;
    protected List<Message> messages;

    public Chat(String chatId, List<Message> messages) {
        this.chatId = chatId;
        this.messages = messages;
    }

    public String getChatId() {
        return chatId;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void addMessage(Message message) {
        this.messages.add(message);
    }

    public int getMessageCount() {
        return messages.size();
    }

    public abstract String getChatName();
}

