package com.employee.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class AppUserDto {
@Column(unique = true)
  private String userName;

  private String password;
@Column(unique = true)
  private String email;
}
