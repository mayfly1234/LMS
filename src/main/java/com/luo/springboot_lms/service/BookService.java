package com.luo.springboot_lms.service;


import com.luo.springboot_lms.common.PageResult;
import com.luo.springboot_lms.dto.BookQueryDTO;
import com.luo.springboot_lms.entity.Book;

import java.util.List;


public interface BookService {
    Integer addBook(Book book);
    boolean deleteBook(Integer bookId);
    boolean updateBook(Book book);
    Book getBookById(Integer bookId);

    //这两个用于分页擦找
    List<Book> searchBooks(BookQueryDTO queryDTO);
    PageResult<Book> searchBooksWithPage(BookQueryDTO queryDTO, int pageNum, int pageSize);
}
