import model.*;
import service.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        MessageService messageService = new MessageService();
        ChatService chatService = new ChatService(messageService);

        User user1 = new User("U001", "Alice");
        User user2 = new User("U002", "Bob");
        User user3 = new User("U003", "Charlie");
        User user4 = new User("U004", "Diana");
        User user5 = new User("U005", "Eve");

        DirectChat chat1 = chatService.createDirectChat("DC001", user1, user2);
        DirectChat chat2 = chatService.createDirectChat("DC002", user3, user4);

        Set<User> groupMembers1 = new HashSet<>(Arrays.asList(user1, user2, user3));
        GroupChat groupChat1 = chatService.createGroupChat("GC001", "Project Team", groupMembers1);

        Set<User> groupMembers2 = new HashSet<>(Arrays.asList(user2, user4, user5));
        GroupChat groupChat2 = chatService.createGroupChat("GC002", "Backend Squad", groupMembers2);

        chatService.sendMessage(chat1, user1, "Hey Bob, how are you?");
        chatService.sendMessage(chat1, user2, "I'm doing great, thanks!");
        chatService.sendMessage(chat1, user1, "Let's meet tomorrow");
        chatService.sendMessage(chat1, user2, "Sure, sounds good");
        chatService.sendMessage(chat1, user1, "Perfect!");
        chatService.sendMessage(chat1, user2, "See you then");

        chatService.sendMessage(chat2, user3, "Hello Diana!");
        chatService.sendMessage(chat2, user4, "Hi Charlie");
        chatService.sendMessage(chat2, user3, "How's your day?");

        chatService.sendMessage(groupChat1, user1, "Meeting at 3 PM");
        chatService.sendMessage(groupChat1, user2, "I'll be there");
        chatService.sendMessage(groupChat1, user3, "Count me in");
        chatService.sendMessage(groupChat1, user1, "Let's discuss the architecture");
        chatService.sendMessage(groupChat1, user2, "Ready to discuss");
        chatService.sendMessage(groupChat1, user3, "Agenda?");
        chatService.sendMessage(groupChat1, user1, "Performance optimization");
        chatService.sendMessage(groupChat1, user2, "Great topic");
        chatService.sendMessage(groupChat1, user3, "Excited!");
        chatService.sendMessage(groupChat1, user1, "Let's start");

        chatService.sendMessage(groupChat2, user2, "Update on database migration");
        chatService.sendMessage(groupChat2, user4, "Status?");
        chatService.sendMessage(groupChat2, user5, "Almost complete");
        chatService.sendMessage(groupChat2, user2, "When will it be done?");
        chatService.sendMessage(groupChat2, user4, "By EOD");
        chatService.sendMessage(groupChat2, user5, "Yes, just some tests left");
        chatService.sendMessage(groupChat2, user2, "Awesome!");
        chatService.sendMessage(groupChat2, user4, "Keep us updated");

//        System.out.println("========== ALL CHATS ==========");
//        for (Chat chat : chatService.getAllChats()) {
//            System.out.println(chat);
//        }

        System.out.println("\n========== MOST ACTIVE USERS ==========");
        List<Map.Entry<User, Integer>> activeUsers = chatService.getMostActiveUsers();
        for (Map.Entry<User, Integer> entry : activeUsers) {
            System.out.println(entry.getKey().getName() + ": " + entry.getValue() + " messages");
        }

        System.out.println("\n========== GROUPS WITH HIGHEST MESSAGE VOLUME ==========");
        List<Map.Entry<Chat, Integer>> groupsWithHighestVolume = chatService.getGroupsWithHighestMessageVolume();
        for (Map.Entry<Chat, Integer> entry : groupsWithHighestVolume) {
            System.out.println(entry.getKey().getChatName() + ": " + entry.getValue() + " messages");
        }

    }
}