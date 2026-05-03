package com.luo.springboot_lms.service;

public interface BorrowService {
    void borrowBook(Integer bookId, Integer readerId, Integer days);
    void returnBook(Integer borrowRecordId);
}