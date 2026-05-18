package com.example.api04.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

  private final String JWT_SECRET =
      "f312795e322c87461a6f3c49e09897c59ca0d5a36245d2a00f08cbc66eee976d";
  private final long JWT_EXPIRATION = 86400000L;

  private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
  }

  // Tạo JWT từ thông tin Authentication
  public String generateToken(Authentication authentication) {
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    Date now = new Date();
    Date expiration = new Date(now.getTime() + JWT_EXPIRATION);
    return Jwts.builder()
        .subject(userDetails.getUsername())
        .issuedAt(now)
        .expiration(expiration)
        .signWith(getSigningKey())
        .compact();
  }

  // 1. Hàm lấy Username từ Token
  public String getUsernameFromJWT(String token) {
    Claims claims = Jwts.parser()
        .verifyWith(getSigningKey())
        .build()
        // BẮT BUỘC dùng parseSignedClaims đối với token có chữ ký
        .parseSignedClaims(token)
        .getPayload(); // Bản 0.12+ dùng getPayload() thay cho getBody()

    return claims.getSubject();
  }

  // Xác thực tính hợp lệ của Token
  // 2. Hàm kiểm tra tính hợp lệ của Token
  public boolean validateToken(String authToken) {
    try {
      Jwts.parser()
          .verifyWith(getSigningKey())
          .build()
          // BẮT BUỘC dùng parseSignedClaims ở đây
          .parseSignedClaims(authToken);
      return true;
    } catch (JwtException | IllegalArgumentException ex) {
      // Hãy in log ra để biết chính xác lỗi gì (hết hạn, sai chữ ký, v.v.)
      System.out.println("JWT Validation Error: " + ex.getMessage());
      return false;
    }
  }
}
