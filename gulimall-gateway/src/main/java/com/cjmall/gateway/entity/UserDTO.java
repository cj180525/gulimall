package com.cjmall.gateway.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserDTO implements Serializable {

    private Long userId;
    private String username;
    private String password;
    private String role;

}