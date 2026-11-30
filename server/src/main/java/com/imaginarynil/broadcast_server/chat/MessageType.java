package com.imaginarynil.broadcast_server.chat;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MessageType {
    CONNECTED("connected"),
    CHATTING("chatting"),
    DISCONNECTED("disconnected");

    private String value;
}
