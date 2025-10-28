package com.lcwd.electronic.store.services;

import java.util.List;

import com.lcwd.electronic.store.dtos.CategoryDto;

public interface CategoryService {
    
    //create category
    CategoryDto createCategory(CategoryDto categoryDto);
    //update category
    CategoryDto updateCategory(CategoryDto categoryDto, String categoryId);
    //delete category
    void deleteCategory(String categoryId);
    //get single category by id
    CategoryDto getCategoryById(String categoryId);
    //get all categories
    public List<CategoryDto> getAll();    

    //search category

}
