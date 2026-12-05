package com.tasara.tasarabeauty.dto.user.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginRequest {

 private String username;
 private String password;
 private String email;
 private String phoneNumber;

}