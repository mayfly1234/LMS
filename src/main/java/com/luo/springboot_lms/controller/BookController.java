package com.luo.springboot_lms.controller;

import com.luo.springboot_lms.common.PageResult;
import com.luo.springboot_lms.dto.BookQueryDTO;
import com.luo.springboot_lms.entity.Book;
import com.luo.springboot_lms.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;


    @PostMapping
    public Integer addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }


    @DeleteMapping("/{bookId}")
    public void deleteBook(@PathVariable Integer bookId) {
        bookService.deleteBook(bookId);
    }


    @PutMapping("/{bookId}")
    public void updateBook(@PathVariable Integer bookId, @RequestBody Book book) {
        book.setBookId(bookId);
        bookService.updateBook(book);
    }


    @GetMapping("/{bookId}")
    public Book getBookById(@PathVariable Integer bookId) {
        return bookService.getBookById(bookId);
    }


    @GetMapping("/search")
    public List<Book> searchBooks(BookQueryDTO queryDTO) {
        return bookService.searchBooks(queryDTO);
    }

    @GetMapping
    public PageResult<Book> getBooksByPage(
            BookQueryDTO queryDTO,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return bookService.searchBooksWithPage(queryDTO, pageNum, pageSize);
    }
}