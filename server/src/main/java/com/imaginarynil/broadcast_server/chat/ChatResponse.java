package com.imaginarynil.broadcast_server.chat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.imaginarynil.broadcast_server.user.UserResponse;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatResponse {
    private String message;
    @JsonFormat(pattern = "dd-MM-yyyy hh:mm:ss")
    private LocalDateTime createdAt;
    private UserResponse user;
}
