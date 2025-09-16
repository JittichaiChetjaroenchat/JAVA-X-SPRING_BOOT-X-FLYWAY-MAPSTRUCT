package com.example.flyway_mapstruct.services;

import com.example.flyway_mapstruct.dtos.UserDTO;
import com.example.flyway_mapstruct.entities.UserEntity;
import com.example.flyway_mapstruct.mappers.UserMapper;
import com.example.flyway_mapstruct.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<UserDTO> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();

        return userMapper.toDTOs(users);
    }

    public Optional<UserDTO> getUserById(Long id) {
        Optional<UserEntity> user = userRepository.findById(id);

        return userMapper.toDTO(user);
    }

    public UserDTO saveUser(UserDTO dto) {
        UserEntity entity = userMapper.toEntity(dto);
        UserEntity savedEntity = userRepository.save(entity);

        return userMapper.toDTO(savedEntity);
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}