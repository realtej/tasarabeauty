package com.tasara.tasarabeauty.service;

import com.tasara.tasarabeauty.dto.user.request.LoginRequest;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

public class LoginService {

    @Autowired UserRepository userRepository;

    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())){
            throw new ResponseException(HttpStatus.CONFLICT, "Email already exists");
        }
        if (userRepository.existsByPhone(user.getPhone())) {
            throw new ResponseException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        if (userRepository.existsByUserName(user.getUserName())) {
            throw new ResponseException(HttpStatus.CONFLICT, "Username already exists");
        }

        return userRepository.save(user);
    }

    public User loginUser(LoginRequest loginRequest) {
        if  (userRepository.existsByEmail(loginRequest.getEmail())) {

        }
        return null;
    }
}
