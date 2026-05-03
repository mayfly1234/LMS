package com.luo.springboot_lms.entity;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class Category {
    private Integer categoryId;
    private String name;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
