package service;

import model.*;

import java.util.*;
import java.util.stream.Collectors;

public class ChatService {
    private List<Chat> chats = new ArrayList<>();
    private Set<User> allUsers = new HashSet<>();
    private MessageService messageService;

    public ChatService(MessageService messageService) {
        this.messageService = messageService;
    }

    public DirectChat createDirectChat(String chatId, User user1, User user2) {
        DirectChat directChat = new DirectChat(chatId, user1, user2, new ArrayList<>());
        chats.add(directChat);
        allUsers.add(user1);
        allUsers.add(user2);
        return directChat;
    }

    public GroupChat createGroupChat(String chatId, String groupName, Set<User> members) {
        GroupChat groupChat = new GroupChat(chatId, groupName, new HashSet<>(members), new ArrayList<>());
        chats.add(groupChat);
        allUsers.addAll(members);
        return groupChat;
    }

    public void sendMessage(Chat chat, User sender, String content) {
        Message message = messageService.createMessage(sender, content);
        chat.addMessage(message);
        sender.incrementMessageCount();
    }

    public List<Chat> getAllChats() {
        return new ArrayList<>(chats);
    }

    public List<Map.Entry<User, Integer>> getMostActiveUsers() {
        return allUsers.stream()
                .map(user -> new AbstractMap.SimpleEntry<>(user, user.getMessageCount()))
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
    }

    public List<Map.Entry<Chat, Integer>> getGroupsWithHighestMessageVolume() {
        return chats.stream()
                .filter(chat -> chat instanceof GroupChat)
                .map(chat -> new AbstractMap.SimpleEntry<>(chat, chat.getMessageCount()))
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
    }

    public List<Map.Entry<Chat, Integer>> getDirectChatsWithHighestMessageVolume() {
        return chats.stream()
                .filter(chat -> chat instanceof DirectChat)
                .map(chat -> new AbstractMap.SimpleEntry<>(chat, chat.getMessageCount()))
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
    }
}

