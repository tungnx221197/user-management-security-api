package com.example.api04.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

  private Long id;

  @NotBlank(message = "Username không được để trống!")
  @Size(min = 3, max = 50, message = "Username phải từ 3 đến 50 ký tự")
  private String username;

  @NotBlank(message = "Email không được để trống!")
  @Email(message = "Email không hợp lệ")
  private String email;

  @NotBlank(message = "Password không được để trống")
  @Size(min = 6, message = "Password phải có ít nhất 6 ký tự")
  private String password;

  @Size(max = 100, message = "Fullname không được vượt quá 100 ký tự")
  private String fullName;

  private Boolean isAdmin;
}
