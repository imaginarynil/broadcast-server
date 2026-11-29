package com.imaginarynil.broadcast_server.chat;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChatMapper {
    Iterable<ChatResponse> toDtos(Iterable<Chat> chats);
}
