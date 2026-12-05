package com.tasara.tasarabeauty.dto.user;

import com.tasara.tasarabeauty.entity.type.Gender;
import com.tasara.tasarabeauty.entity.type.Role;
import com.tasara.tasarabeauty.entity.type.UserStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserProfileDTO {

    private Long id;
    private String userName;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private LocalDateTime lastLogin;
    private UserStatus userStatus;
    private Role role;
    private Gender gender;

}
