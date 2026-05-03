package com.luo.springboot_lms.mapper;

import com.luo.springboot_lms.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface CategoryMapper {

    @Options(useGeneratedKeys = true, keyProperty = "categoryId")
    @Insert("INSERT INTO category(name, description) VALUES(#{name}, #{description})")
    int insertCategory(Category category);

    @Delete("DELETE FROM category WHERE id = #{categoryId}")
    int deleteCategoryById(Integer categoryId);

    @Update("UPDATE category SET name = #{name}, description = #{description} WHERE id = #{categoryId}")
    int updateCategory(Category category);

    @Select("SELECT id AS categoryId, name, description FROM category WHERE id = #{categoryId}")
    Category selectCategoryById(Integer categoryId);

    @Select("SELECT COUNT(*) FROM book WHERE category_id = #{categoryId}")
    int countBooksByCategoryId(Integer categoryId);

    @Select("SELECT id AS categoryId, name, description FROM category")
    List<Category> selectAllCategories();
}
