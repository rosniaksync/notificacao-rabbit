package com.ms.user_microsservice.controller;

import com.ms.user_microsservice.dto.UserDto;
import com.ms.user_microsservice.entity.UserEntity;
import com.ms.user_microsservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<UserEntity> salvarUsuario(@RequestBody @Valid UserDto userDto) {
        UserEntity user = service.salvar(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
