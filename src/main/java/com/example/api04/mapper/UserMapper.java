package com.example.api04.mapper;

import com.example.api04.dto.UserDto;
import com.example.api04.dto.UserPublicDto;
import com.example.api04.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
  UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

  UserDto toDto(User user);
  User toEntity(UserDto userDto);
  UserPublicDto toPublicDto(User user);
}
