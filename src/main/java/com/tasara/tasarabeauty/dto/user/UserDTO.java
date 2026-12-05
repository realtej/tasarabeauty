package com.tasara.tasarabeauty.dto.user;

import com.tasara.tasarabeauty.entity.type.Gender;
import com.tasara.tasarabeauty.entity.type.Role;
import com.tasara.tasarabeauty.entity.type.UserStatus;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Long id;
    private String username;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
    private String password;
    private UserStatus userStatus;
    private Role role;
    private Gender gender;
}
