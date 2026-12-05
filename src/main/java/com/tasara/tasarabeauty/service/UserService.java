package com.tasara.tasarabeauty.service;

import com.tasara.tasarabeauty.dto.user.PatchRequestDTO;
import com.tasara.tasarabeauty.dto.user.UserProfileDTO;
import com.tasara.tasarabeauty.dto.user.request.UpdateRequest;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.entity.type.UserStatus;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.mapper.UserMapper;
import com.tasara.tasarabeauty.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public PatchRequestDTO updateUser(String username, UpdateRequest updateRequest) {

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "User not found"));

        if (updateRequest.getUsername() != null) {
            user.setUserName(updateRequest.getUsername());
        }

        if (updateRequest.getEmail() != null) {
            user.setEmail(updateRequest.getEmail());
        }

        if (updateRequest.getPhoneNumber() != null) {
            user.setPhone(updateRequest.getPhoneNumber());
        }

        if (updateRequest.getPassword() != null) {
            user.setPasswordHash(updateRequest.getPassword());
        }

        if (updateRequest.getAddress() != null) {
            user.setAddress(updateRequest.getAddress());
        }

        User updatedUser = userRepository.save(user);

        return UserMapper.patchRequestDTO(updatedUser);
    }

    public User deleteUser(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "User not found"));
        userRepository.delete(user);
        return user;
    }

    public User deactivateUser(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "User not found"));

        user.setUserStatus(UserStatus.Inactive);

        userRepository.save(user);
        return user;
    }

    public User activeUser(String username) {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "User not found"));

        user.setUserStatus(UserStatus.Active);

        userRepository.save(user);
        return user;
    }

    public List<UserProfileDTO> userProfileDTO(String username) {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::userProfileDTO)
                .toList();
    }

}