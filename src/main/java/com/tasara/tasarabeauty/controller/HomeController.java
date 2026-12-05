package com.tasara.tasarabeauty.controller;

import com.tasara.tasarabeauty.dto.request.SortString;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/tasara/home")
public class HomeController {

    @Autowired
    HomeService homeService;

    @GetMapping("")
    public ResponseEntity<?> getProducts() {
        try {
            return ResponseEntity.status(OK).body(homeService.getHomeProducts());
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @PostMapping("/sort")
    public ResponseEntity<?> sortProducts(@ModelAttribute SortString sort) {
        try {
            return ResponseEntity.status(OK).body(homeService.sortingProduct(sort));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }
}
