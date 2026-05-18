package com.example.api04.controller;

import com.example.api04.dto.UserDto;
import com.example.api04.dto.UserPublicDto;
import com.example.api04.entity.User;
import com.example.api04.service.UserService;
import jakarta.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @PostMapping
  public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
    return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<UserPublicDto>> getAllUsers() {
    return ResponseEntity.ok(userService.getAllUsers());
  }

  @GetMapping("/{id}")
  public ResponseEntity<UserPublicDto> getUserById(@PathVariable long id) {
    return ResponseEntity.ok(userService.getUsersById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<UserPublicDto> updateUser(@PathVariable long id,
      @Valid @RequestBody UserDto userDto) {
    return new ResponseEntity<>(userService.updateUser(id, userDto), HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, String>> deleteUser(@PathVariable long id) {
    userService.deleteUser(id);
    return ResponseEntity.ok().body(Collections.singletonMap("message", "Xóa dữ liệu thành công!"));
  }

  @PatchMapping("/{id}/isAdmin")
  public ResponseEntity<UserPublicDto> updateIsAdmin(@PathVariable long id) {
    UserPublicDto user = userService.updateIsAdmin(id, true);
    return new ResponseEntity<>(user, HttpStatus.OK);
  }

  @PatchMapping("/{id}/isNotAdmin")
  public ResponseEntity<UserPublicDto> updateIsNotAdmin(@PathVariable long id) {
    UserPublicDto user = userService.updateIsAdmin(id, false);
    return new ResponseEntity<>(user, HttpStatus.OK);
  }
}
