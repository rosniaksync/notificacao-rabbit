package com.ms.user_microsservice.service;

import com.ms.user_microsservice.dto.UserDto;
import com.ms.user_microsservice.entity.UserEntity;
import com.ms.user_microsservice.producer.UserProducer;
import com.ms.user_microsservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserProducer userProducer;

    public UserEntity salvar(UserDto userDto) {

        UserEntity user = UserEntity.builder()
                .nome(userDto.nome())
                .email(userDto.email())
                .build();

        UserEntity userSalvo = userRepository.save(user);
        userProducer.publishMessageEmail(userSalvo);
        return userSalvo;
    }
}
