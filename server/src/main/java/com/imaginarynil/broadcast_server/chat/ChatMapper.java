package com.imaginarynil.broadcast_server.chat;

import com.imaginarynil.broadcast_server.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChatMapper {
    @Mapping(source = "message", target = "content")
    @Mapping(source = "user.username", target = "username")
    ChatResponse toDto(Chat chat);
}
