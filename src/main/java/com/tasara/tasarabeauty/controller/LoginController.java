package com.tasara.tasarabeauty.controller;

import com.tasara.tasarabeauty.dto.user.request.LoginRequest;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.repository.AdminRepository;
import com.tasara.tasarabeauty.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("tasara/login")
public class LoginController {


    @Autowired
    private ProductService productService;

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            return null;
        } catch (ResponseException ex) {
            return null;
        }
    }
}