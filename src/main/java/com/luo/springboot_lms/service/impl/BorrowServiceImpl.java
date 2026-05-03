package com.luo.springboot_lms.service.impl;

import com.luo.springboot_lms.entity.Book;
import com.luo.springboot_lms.entity.BorrowRecord;
import com.luo.springboot_lms.entity.Reader;
import com.luo.springboot_lms.mapper.BookMapper;
import com.luo.springboot_lms.mapper.BorrowRecordMapper;
import com.luo.springboot_lms.mapper.ReaderMapper;
import com.luo.springboot_lms.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private ReaderMapper readerMapper;

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    @Override
    @Transactional
    public void borrowBook(Integer bookId, Integer readerId, Integer days) {
        Book book = bookMapper.selectBookById(bookId);
        if (book == null) {
            throw new RuntimeException("图书不存在");
        }
        if (book.getStock() <= 0) {
            throw new RuntimeException("库存不足，无法借阅");
        }


        Reader reader = readerMapper.selectReaderById(readerId);
        if (reader == null) {
            throw new RuntimeException("读者不存在");
        }


        int updated = bookMapper.decrementStock(bookId);
        if (updated != 1) {
            throw new RuntimeException("减库存失败，请稍后重试");
        }


        BorrowRecord record = new BorrowRecord();
        record.setBookId(bookId);
        record.setReaderId(readerId);
        LocalDateTime now = LocalDateTime.now();
        record.setBorrowDate(now);
        record.setDueDate(now.plusDays(days != null ? days : 14)); // 默认14天
        record.setReturnDate(null);

        int inserted = borrowRecordMapper.insertBorrowRecord(record);
        if (inserted != 1) {
            throw new RuntimeException("借阅记录创建失败");
        }
    }

    @Override
    @Transactional
    public void returnBook(Integer borrowRecordId) {
        BorrowRecord record = borrowRecordMapper.selectById(borrowRecordId);
        if (record == null) {
            throw new RuntimeException("借阅记录不存在");
        }
        if (record.getReturnDate() != null) {
            throw new RuntimeException("该书已经归还过了");
        }

        int updated = borrowRecordMapper.updateReturnDate(borrowRecordId, LocalDateTime.now());
        if (updated != 1) {
            throw new RuntimeException("归还失败，无法更新借阅记录");
        }

        Integer bookId = record.getBookId();
        int incUpdated = bookMapper.incrementStock(bookId);
        if (incUpdated != 1) {
            throw new RuntimeException("归还失败，增加库存异常");
        }
    }
}