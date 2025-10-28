package com.lcwd.electronic.store.services.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.modelmapper.internal.bytebuddy.asm.Advice.Return;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.electronic.store.dtos.CategoryDto;
import com.lcwd.electronic.store.entities.Category;
import com.lcwd.electronic.store.exceptions.ResourceNotFoundException;
import com.lcwd.electronic.store.repositories.CategoryRepository;
import com.lcwd.electronic.store.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        //creating categoryId randomly
        String categoryId=UUID.randomUUID().toString();
        categoryDto.setCategoryId(categoryId);
        Category category=mapper.map(categoryDto,Category.class);
        Category savedCategory=categoryRepository.save(category);
        return mapper.map(savedCategory,CategoryDto.class);

    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found"));
        category.setTitle(categoryDto.getTitle());
        category.setCoverImage(categoryDto.getCoverImage());
        category.setDescription(categoryDto.getDescription());
        categoryRepository.save(category);
       return  mapper.map(category, CategoryDto.class);
    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("category not found"));
        categoryRepository.delete(category);
    }

    @Override
    public CategoryDto getCategoryById(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category for given id not found"));
        return mapper.map(category, CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAll() {
        List<Category>categories=categoryRepository.findAll();  
        List<CategoryDto>categoryDtos=new ArrayList<>();

        for (Category category : categories) {
           CategoryDto c= mapper.map(category, CategoryDto.class);
           categoryDtos.add(c);
        }
        return categoryDtos;
    }

    
    
}
