package model;

import java.util.List;
import java.util.Set;

public class GroupChat extends Chat {
    private String groupName;
    private Set<User> members;

    public GroupChat(String chatId, String groupName, Set<User> members, List<Message> messages) {
        super(chatId, messages);
        this.groupName = groupName;
        this.members = members;
    }

    public String getGroupName() {
        return groupName;
    }

    public Set<User> getMembers() {
        return members;
    }

    public void addMember(User user) {
        this.members.add(user);
    }

    public int getMemberCount() {
        return members.size();
    }

    @Override
    public String getChatName() {
        return groupName;
    }

    @Override
    public String toString() {
        return "GroupChat{" +
                "chatId='" + chatId + '\'' +
                ", groupName='" + groupName + '\'' +
                ", memberCount=" + members.size() +
                ", messageCount=" + messages.size() +
                '}';
    }
}

