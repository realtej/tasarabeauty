package com.tasara.tasarabeauty.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PatchRequestDTO{
    private String username;
    private String email;
    private String phoneNumber;
    private String address;

    public PatchRequestDTO() {

    }
}
