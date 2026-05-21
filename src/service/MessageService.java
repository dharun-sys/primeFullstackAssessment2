package service;

import model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class MessageService {
    private int messageCounter = 0;

    public Message createMessage(User sender, String content) {
        String messageId = "MSG_" + ++messageCounter;
        return new Message(messageId, sender, content, LocalDateTime.now());
    }

    public List<Message> getMessagesBySender(User sender, List<Message> messages) {
        return messages.stream()
                .filter(msg -> msg.getSender().equals(sender))
                .collect(Collectors.toList());
    }

    public int getTotalMessagesFromUser(User user, List<Chat> chats) {
        int count = 0;
        for (Chat chat : chats) {
            for (Message msg : chat.getMessages()) {
                if (msg.getSender().equals(user)) {
                    count++;
                }
            }
        }
        return count;
    }
}

