package com.imaginarynil.broadcast_server.chat;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@CrossOrigin
@AllArgsConstructor
public class ChatController {
    ChatService chatService;
    ChatMapper chatMapper;

    public String getCurrentDateTime() {
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm");
        return localDateTime.format(dateTimeFormatter);
    }

    @MessageMapping("/chat.connectUser")
    @SendTo("/topic/public")
    public ChatMessage connectUser(@Payload ChatMessage chatMessage) throws Exception {
        String content = chatMessage.getUsername() + " joined the chat";
        ChatMessage response = new ChatMessage(null, content, MessageType.CONNECTED.getValue(), getCurrentDateTime());
        chatService.saveChat(response);
        return response;
    }

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) throws Exception {
        ChatMessage response = new ChatMessage(chatMessage.getUsername(), chatMessage.getContent(), MessageType.CHATTING.getValue(), getCurrentDateTime());
        chatService.saveChat(response);
        return response;
    }

    @MessageMapping("/chat.disconnectUser")
    @SendTo("/topic/public")
    public ChatMessage disconnectUser(@Payload ChatMessage chatMessage) throws Exception {
        String content = chatMessage.getUsername() + " left the chat";
        ChatMessage response = new ChatMessage(null, content, MessageType.DISCONNECTED.getValue(), getCurrentDateTime());
        chatService.saveChat(response);
        return response;
    }

    @PostMapping("/chat")
    public ResponseEntity<Void> testSaveChat(@RequestBody ChatMessage chatMessage) {
        chatService.saveChat(chatMessage);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/chat")
    public ResponseEntity<List<ChatResponse>> findAllChats() {
//        Iterable<ChatResponse> response = chatMapper.toDtos(chatService.findAllChats());
        ArrayList<Chat> chats = new ArrayList<>();
        chatService.findAllChats().forEach(chats::add);
        return ResponseEntity.ok().body(chats.stream().map(chatMapper::toDto).collect(Collectors.toList()));
    }
}
