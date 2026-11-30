package com.imaginarynil.broadcast_server.user;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
@AllArgsConstructor
public class UserController {
    UserService userService;
    UserMapper userMapper;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody User user) {
        UserResponse response = userMapper.toDto(userService.createUser(user));
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
