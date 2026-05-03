package com.luo.springboot_lms.entity;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class Reader {
    private Integer readerId;
    private String name;
    private String phone;
    private String email;
    private LocalDateTime createdTime;
}
