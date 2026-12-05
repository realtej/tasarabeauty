package com.tasara.tasarabeauty.mapper;

import com.tasara.tasarabeauty.dto.user.PatchRequestDTO;
import com.tasara.tasarabeauty.dto.user.UserProfileDTO;
import com.tasara.tasarabeauty.entity.user.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static PatchRequestDTO patchRequestDTO(User user) {
        PatchRequestDTO dto = new PatchRequestDTO();

        dto.setUsername(user.getUserName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhone());
        dto.setAddress(user.getAddress());

        return dto;
    }

    public static UserProfileDTO userProfileDTO(User user) {
        UserProfileDTO dto = new UserProfileDTO();

        dto.setId(user.getId());
        dto.setUserName(user.getUserName());
        dto.setFirstname(user.getFirstname());
        dto.setLastname(user.getLastname());
        dto.setEmail(user.getEmail());
        dto.setFirstname(user.getFirstname());
        dto.setLastLogin(user.getLastLogin());
        dto.setUserStatus(user.getUserStatus());
        dto.setRole(user.getRole());
        dto.setGender(user.getGender());

        return dto;
    }
}
