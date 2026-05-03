package com.luo.springboot_lms.mapper;

import com.luo.springboot_lms.entity.BorrowRecord;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface BorrowRecordMapper {


    @Options(useGeneratedKeys = true, keyProperty = "borrowRecordId")
    @Insert("INSERT INTO borrow_record(book_id, reader_id, borrow_date, due_date) " +
            "VALUES(#{bookId}, #{readerId}, #{borrowDate}, #{dueDate})")
    int insertBorrowRecord(BorrowRecord borrowRecord);//添加jilu


    @Update("UPDATE borrow_record SET return_date = #{returnDate} WHERE id = #{borrowRecordId}")
    int updateReturnDate(@Param("borrowRecordId") Integer id, @Param("returnDate") LocalDateTime returnDate);
    //修改还书时间

    @Select("SELECT id AS borrowRecordId, book_id AS bookId, reader_id AS readerId, " +
            "borrow_date AS borrowDate, due_date AS dueDate, return_date AS returnDate " +
            "FROM borrow_record WHERE id = #{borrowRecordId}")
    BorrowRecord selectById(Integer id);//查询


    @Select("SELECT id AS borrowRecordId, book_id AS bookId, reader_id AS readerId, " +
            "borrow_date AS borrowDate, due_date AS dueDate, return_date AS returnDate " +
            "FROM borrow_record WHERE reader_id = #{readerId} AND return_date IS NULL")
    List<BorrowRecord> selectUnreturnedByReaderId(Integer readerId);//查询未还


    @Select("SELECT id AS borrowRecordId, book_id AS bookId, reader_id AS readerId, " +
            "borrow_date AS borrowDate, due_date AS dueDate, return_date AS returnDate " +
            "FROM borrow_record WHERE reader_id = #{readerId}")
    List<BorrowRecord> selectByReaderId(Integer readerId);//查询读者阶的所有书
}