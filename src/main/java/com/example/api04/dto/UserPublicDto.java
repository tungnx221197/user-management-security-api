package com.example.api04.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserPublicDto {

  private Long id;
  private String username;
  private String email;
  private String fullName;
//  private Boolean isAdmin;
}
