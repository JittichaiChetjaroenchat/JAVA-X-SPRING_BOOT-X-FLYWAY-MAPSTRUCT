package com.example.flyway_mapstruct.mappers;

import com.example.flyway_mapstruct.dtos.UserDTO;
import com.example.flyway_mapstruct.entities.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(UserEntity entity);
    UserEntity toEntity(UserDTO dto);

    default Optional<UserDTO> toDTO(Optional<UserEntity> entity) {
        return entity.map(this::toDTO);
    }

    List<UserDTO> toDTOs(List<UserEntity> entities);
}