package com.imaginarynil.broadcast_server.chat;

import com.imaginarynil.broadcast_server.user.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChatMapper {
    Iterable<ChatResponse> toDtos(Iterable<Chat> chats);

    default ChatResponse map(Chat chat) {
        ChatResponse chatResponse = new ChatResponse();
        chatResponse.setContent(chat.getMessage());
        chatResponse.setType(chat.getType());
        chatResponse.setCreatedAt(chat.getCreatedAt());
        User user = chat.getUser();
        if (user != null) {
            chatResponse.setUsername(user.getUsername());
        }
        return chatResponse;
    }
}
