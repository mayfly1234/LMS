package com.luo.springboot_lms.controller;

import com.luo.springboot_lms.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public void borrowBook(@RequestParam Integer bookId,
                           @RequestParam Integer readerId,
                           @RequestParam(defaultValue = "14") Integer days) {
        borrowService.borrowBook(bookId, readerId, days);
    }

    @PutMapping("/{borrowRecordId}")
    public void returnBook(@PathVariable Integer borrowRecordId) {
        borrowService.returnBook(borrowRecordId);
    }
}