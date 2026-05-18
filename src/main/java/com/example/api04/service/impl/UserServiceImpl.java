package com.example.api04.service.impl;

import com.example.api04.dto.UserDto;
import com.example.api04.dto.UserPublicDto;
import com.example.api04.entity.User;
import com.example.api04.exception.ResourceNotFoundException;
import com.example.api04.mapper.UserMapper;
import com.example.api04.repository.UserRepository;
import com.example.api04.service.UserService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final PasswordEncoder passwordEncoder;

  @Override
  public UserDto createUser(UserDto userDto) {
    if (userRepository.existsByEmail(userDto.getEmail())) {
      throw new ResourceNotFoundException("Email đã được sử dụng!");
    }

    if (userRepository.existsByUsername(userDto.getUsername())) {
      throw new ResourceNotFoundException("Username đã được sử dụng");
    }

    userDto.setId(null);
    User user = userMapper.toEntity(userDto);
    user.setPassword(passwordEncoder.encode(userDto.getPassword()));
    User savedUser = userRepository.save(user);
    return userMapper.toDto(savedUser);
  }

  @Override
  public List<UserPublicDto> getAllUsers() {
    List<User> users = userRepository.findAll();
    return users.stream().map(userMapper::toPublicDto).collect(Collectors.toList());
  }

  @Override
  public UserPublicDto getUsersById(long id) {
    User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User"
        + " không tồn tại!"));

    return userMapper.toPublicDto(user);
  }

  @Override
  public UserPublicDto updateUser(long id, UserDto userDto) {
    User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User"
        + " không tồn tại!"));

    user.setEmail(userDto.getEmail());
    user.setUsername(userDto.getUsername());
    String password = passwordEncoder.encode(userDto.getPassword());
    user.setPassword(password);
    user.setFullName(userDto.getFullName());
    user.setIsAdmin(userDto.getIsAdmin());

    return userMapper.toPublicDto(userRepository.save(user));
  }

  @Override
  public void deleteUser(long id) {
    User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User"
        + " không tồn tại!"));
    userRepository.delete(user);
  }

  @Override
  public UserPublicDto updateIsAdmin(long id, boolean admin) {
    User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User"
        + " không tồn tại!"));
    user.setIsAdmin(admin);
    User savedUser = userRepository.save(user);
    return userMapper.toPublicDto(savedUser);
  }
}
