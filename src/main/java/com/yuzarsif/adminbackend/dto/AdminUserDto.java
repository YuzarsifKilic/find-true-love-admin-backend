package com.yuzarsif.adminbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminUserDto {
    private String id;
    private String email;
    private String firstName;
    private String lastName;
    private String gender;
    private Integer age;
    private String membership;
    private Boolean isBanned;
    private Boolean isOnline;
    private LocalDate createdDate;
    private LocalDateTime lastOnline;
    private String mainPhoto;
    private String role;
}
