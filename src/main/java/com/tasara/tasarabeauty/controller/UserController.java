package com.tasara.tasarabeauty.controller;


import com.tasara.tasarabeauty.dto.user.request.LoginRequest;
import com.tasara.tasarabeauty.dto.user.request.UpdateRequest;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.exception.EntityIntegrityException;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;


@RestController
@RequestMapping("tasara/u")
public class UserController {

    @Autowired
    private UserService userService;

    @DeleteMapping("/{username}/delete")
    public ResponseEntity<?> deleteUser(@PathVariable String username) {
        try {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.deleteUser(username));
        } catch (EntityIntegrityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getIntegrityError());
        }
    }

    @DeleteMapping("/{username}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable String username) {
        try {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.deactivateUser(username));
        } catch (EntityIntegrityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getIntegrityError());
        }
    }

    @DeleteMapping("/{username}/activate")
    public ResponseEntity<?> activateUser(@PathVariable String username) {
        try {
            return ResponseEntity.status(ACCEPTED).body(userService.activeUser(username));
        } catch (EntityIntegrityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getIntegrityError());
        }
    }

    @PatchMapping("/{username}/update")
    public ResponseEntity<?> updateUser(@PathVariable String username,@RequestBody UpdateRequest updateRequest) {
        try {
            return ResponseEntity.status(OK)
                    .body(userService.updateUser(username, updateRequest));
        } catch (EntityIntegrityException e) {
            return ResponseEntity.status(BAD_REQUEST)
                    .body(e.getIntegrityError());
        }
    }
}