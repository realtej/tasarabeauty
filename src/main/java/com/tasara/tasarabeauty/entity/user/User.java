package com.tasara.tasarabeauty.entity.user;

import com.tasara.tasarabeauty.entity.type.Gender;
import com.tasara.tasarabeauty.entity.type.Role;
import com.tasara.tasarabeauty.entity.type.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @Column(name = "Id",nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "userName",nullable = false,length = 20, unique = true ,updatable = true)
    private String userName;

    @Column(name = "firstName",nullable = false,length = 30)
    private String firstname;

    @Column(name = "lastName",nullable = false,length = 30)
    private String lastname;

    @Column(name = "Email",unique = true,nullable = false,updatable = false)
    private String email;

    @Column(name = "Phone",unique = true ,nullable = false,length = 15)
    private String phone;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

    @Column(name = "lastLogin")
    private LocalDateTime lastLogin;

    @Column(name = "passwordHash",length = 30)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private UserStatus userStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "role",nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender",nullable = false)
    private Gender gender;

    @Column(name = "address")
    private String address;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
