package com.luo.springboot_lms.service;

import com.luo.springboot_lms.entity.Category;

import java.util.List;

public interface CategoryService {

    Integer addCategory(Category category);

    boolean deleteCategory(Integer categoryId);

    boolean updateCategory(Category category);

    Category selectCategoryById(Integer categoryId);

    List<Category> getAllCategories();
}
