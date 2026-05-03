package com.luo.springboot_lms.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luo.springboot_lms.common.PageResult;
import com.luo.springboot_lms.dto.BookQueryDTO;
import com.luo.springboot_lms.entity.Book;
import com.luo.springboot_lms.mapper.BookMapper;
import com.luo.springboot_lms.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public Integer addBook(Book book) {
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("图书价格不能为负数");
        }
        if (book.getStock() == null || book.getStock() < 0) {
            throw new RuntimeException("图书库存不能为负数");
        }
        if (!StringUtils.hasText(book.getTitle())) {
            throw new RuntimeException("书名不能为空");
        }//处理不正确的输入

        int rows = bookMapper.insertBook(book);
        if (rows > 0) {
            return book.getBookId();
        } else {
            throw new RuntimeException("新增图书失败");
        }

    }

    @Override
    public boolean deleteBook(Integer bookId) {
        int borroeCount = bookMapper.countUnreturnedBorrowRecords(bookId);
        if (borroeCount > 0) {
            throw new RuntimeException("有未还的借阅记录，不能删除");
        }
        int rows = bookMapper.deleteBookById(bookId);
        return rows > 0;
    }

    @Override
    public boolean updateBook(Book book) {
        if (book.getBookId() == null) {
            throw new RuntimeException("图书ID不能为空");
        }
        if (book.getPrice() != null && book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("图书价格不能为负数");
        }
        if (book.getStock() != null && book.getStock() < 0) {
            throw new RuntimeException("图书库存不能为负数");
        }
        int rows = bookMapper.updateBook(book);
        return rows > 0;

    }

    @Override
    public Book getBookById(Integer bookId) {
        return bookMapper.selectBookById(bookId);
    }

    @Override
    public List<Book> searchBooks(BookQueryDTO queryDTO) {
        return bookMapper.selectBooksByCondition(queryDTO);
    }

    @Override  //条件查询带分页
    public PageResult<Book> searchBooksWithPage(BookQueryDTO queryDTO, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Book> books = bookMapper.selectBooksByCondition(queryDTO);
        PageInfo<Book> pageInfo = new PageInfo<>(books);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList());

    }
}
