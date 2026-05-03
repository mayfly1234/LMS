package com.luo.springboot_lms.mapper;

import com.luo.springboot_lms.entity.Reader;
import org.apache.ibatis.annotations.*;

@Mapper
public interface ReaderMapper {


    @Options(useGeneratedKeys = true, keyProperty = "readerId")
    @Insert("INSERT INTO reader(name, phone, email) VALUES(#{name}, #{phone}, #{email})")
    int insertReader(Reader reader);


    @Select("SELECT id AS readerId, name, phone, email, created_time AS createdTime FROM reader WHERE id = #{readerId}")
    Reader selectReaderById(Integer readerId);


     @Delete("DELETE FROM reader WHERE id = #{ReaderId}")
     int deleteReaderById(Integer id);

}