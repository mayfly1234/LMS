package com.luo.springboot_lms.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Book {
    private Integer bookId;
    private String title;
    private String author;
    private Integer categoryId;
    private BigDecimal price;
    private Integer stock;
    private String publisher;
    private LocalDate publishDate;
    private String isbn;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
