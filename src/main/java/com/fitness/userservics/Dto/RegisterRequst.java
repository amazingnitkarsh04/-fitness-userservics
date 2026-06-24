package com.fitness.userservics.Dto;

import lombok.Data;

@Data
public class RegisterRequst {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
}
