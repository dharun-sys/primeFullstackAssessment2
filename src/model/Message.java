package model;

import java.time.LocalDateTime;

public class Message {
    private String messageId;
    private User sender;
    private String content;
    private LocalDateTime timestamp;

    public Message(String messageId, User sender, String content, LocalDateTime timestamp) {
        this.messageId = messageId;
        this.sender = sender;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getMessageId() {
        return messageId;
    }

    public User getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Message{" +
                "messageId='" + messageId + '\'' +
                ", sender=" + sender.getName() +
                ", content='" + content + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}

