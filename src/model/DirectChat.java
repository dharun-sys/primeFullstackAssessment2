package model;

import java.util.List;

public class DirectChat extends Chat {
    private User user1;
    private User user2;

    public DirectChat(String chatId, User user1, User user2, List<Message> messages) {
        super(chatId, messages);
        this.user1 = user1;
        this.user2 = user2;
    }

    public User getUser1() {
        return user1;
    }

    public User getUser2() {
        return user2;
    }

    @Override
    public String getChatName() {
        return user1.getName() + " - " + user2.getName();
    }

    @Override
    public String toString() {
        return "DirectChat{" +
                "chatId='" + chatId + '\'' +
                ", user1=" + user1.getName() +
                ", user2=" + user2.getName() +
                ", messageCount=" + messages.size() +
                '}';
    }
}

