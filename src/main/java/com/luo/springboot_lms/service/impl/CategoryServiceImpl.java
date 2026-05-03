package com.luo.springboot_lms.service.impl;

import com.luo.springboot_lms.entity.Category;
import com.luo.springboot_lms.mapper.CategoryMapper;
import com.luo.springboot_lms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public Integer addCategory(Category category) {
        if (category.getName() == null || category.getName().trim().isEmpty()) {
        throw new RuntimeException("分类名称不能为空");
    }
        categoryMapper.insertCategory(category);
        return category.getCategoryId();
    }

    @Override
    public boolean deleteCategory(Integer categoryId) {
        int bookCount = categoryMapper.countBooksByCategoryId(categoryId);
        if (bookCount > 0) {
            throw new RuntimeException("该分类下还有图书，无法删除");
        }

        return categoryMapper.deleteCategoryById(categoryId) > 0;
    }

    @Override
    public boolean updateCategory(Category category) {
        if (category.getCategoryId() == null) {
            throw new RuntimeException("分类ID不能为空");
        }
        if (category.getName() == null || category.getName().trim().isEmpty()) {
            throw new RuntimeException("分类名称不能为空");
        }
        return categoryMapper.updateCategory(category) > 0;
    }

    @Override
    public Category selectCategoryById(Integer categoryId) {
        return categoryMapper.selectCategoryById(categoryId);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryMapper.selectAllCategories();
    }
}
