package com.luo.springboot_lms.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookQueryDTO {
    private String title;       // 模糊查询
    private String author;
    private String categoryId;
    private String publisher;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer minStock;
}