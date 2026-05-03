package com.luo.springboot_lms.mapper;

import com.luo.springboot_lms.dto.BookQueryDTO;
import com.luo.springboot_lms.entity.Book;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BookMapper {


    @Options(useGeneratedKeys = true, keyProperty = "bookId")
    @Insert("INSERT INTO book(title, author, category_id, price, stock, publisher, publish_date, isbn, description) " +
            "VALUES(#{title}, #{author}, #{categoryId}, #{price}, #{stock}, #{publisher}, #{publishDate}, #{isbn}, #{description})")
    int insertBook(Book book);

    @Delete("DELETE FROM book WHERE id = #{bookId}")
    int deleteBookById(Integer bookId);


    @Update("UPDATE book SET title=#{title}, author=#{author}, category_id=#{categoryId}, price=#{price}, " +
            "stock=#{stock}, publisher=#{publisher}, publish_date=#{publishDate}, isbn=#{isbn}, description=#{description} " +
            "WHERE id = #{bookId}")
    int updateBook(Book book);


    @Select("SELECT id AS bookId, title, author, category_id AS categoryId, price, stock, publisher, " +
            "publish_date AS publishDate, isbn, description, created_time AS createTime, updated_time AS updateTime " +
            "FROM book WHERE id = #{bookId}")
    Book selectBookById(Integer bookId);

    // 条件查询
    List<Book> selectBooksByCondition(BookQueryDTO queryDTO);

    // 查询未归还的借阅数量（用于删除校验）
    @Select("SELECT COUNT(*) FROM borrow_record WHERE book_id = #{bookId} AND return_date IS NULL")
    int countUnreturnedBorrowRecords(Integer bookId);

    @Update("UPDATE book SET stock = stock - 1 WHERE id = #{bookId}")
    int decrementStock(Integer bookId);//用于处理借阅
    @Update("UPDATE book SET stock = stock + 1 WHERE id = #{bookId}")
    int incrementStock(Integer bookId);
}