package com.example.api04.dto;

public record JwtResponse(String accessToken, String tokenType) {

  public JwtResponse(String accessToken) {
    this(accessToken, "Bearer");
  }
}
