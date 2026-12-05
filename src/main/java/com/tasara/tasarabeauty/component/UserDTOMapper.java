package com.tasara.tasarabeauty.component;

import com.tasara.tasarabeauty.dto.user.UserDTO;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.entity.type.Role;
import org.springframework.stereotype.Component;

@Component
public class UserDTOMapper {

    public UserDTO UserAdminDetailedDTO(User user) {
        if (user == null || user.getRole() != Role.ADMIN) {
            return null;
        }

        UserDTO userdto = new UserDTO();

            userdto.setId(user.getId());
            userdto.setFirstname(user.getFirstname());
            userdto.setLastname(user.getLastname());
            userdto.setEmail(user.getEmail());
            userdto.setPhone(user.getPhone());
            userdto.setCreatedAt(user.getCreatedAt());
            userdto.setUpdatedAt(user.getUpdatedAt());
            userdto.setLastLogin(user.getLastLogin());
            userdto.setUserStatus(user.getUserStatus());
            userdto.setRole(user.getRole());
            userdto.setGender(user.getGender());
            //for security
            userdto.setPassword(null);

            return userdto;
    }

    public UserDTO UserDetailedDTO(User user) {
        if (user == null || user.getRole() != Role.USER) {
            return null;
        }

        UserDTO userdto = new UserDTO();
        userdto.setId(user.getId());
        userdto.setFirstname(user.getFirstname());
        userdto.setLastname(user.getLastname());
        userdto.setEmail(user.getEmail());
        userdto.setPhone(user.getPhone());
        userdto.setLastLogin(user.getLastLogin());
        userdto.setUserStatus(user.getUserStatus());
        userdto.setRole(user.getRole());
        userdto.setGender(user.getGender());
        userdto.setUserStatus(user.getUserStatus());

        return userdto;
    }
}