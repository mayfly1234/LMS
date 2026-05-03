package com.luo.springboot_lms.entity;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class BorrowRecord {
    private Integer borrowRecordId;
    private Integer bookId;
    private Integer readerId;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;

}
