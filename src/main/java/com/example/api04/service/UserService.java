package com.example.api04.service;

import com.example.api04.dto.UserDto;
import com.example.api04.dto.UserPublicDto;
import java.util.List;

public interface UserService {

  UserDto createUser(UserDto userDto);

  List<UserPublicDto> getAllUsers();

  UserPublicDto getUsersById(long id);

  UserPublicDto updateUser(long id, UserDto userDto);

  void deleteUser(long id);

  UserPublicDto updateIsAdmin(long id, boolean admin);
}
