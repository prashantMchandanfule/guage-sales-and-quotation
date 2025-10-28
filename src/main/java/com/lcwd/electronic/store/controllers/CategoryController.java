package com.lcwd.electronic.store.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwd.electronic.store.dtos.ApiResponseMessage;
import com.lcwd.electronic.store.dtos.CategoryDto;
import com.lcwd.electronic.store.dtos.ProductDto;
import com.lcwd.electronic.store.services.CategoryService;
import com.lcwd.electronic.store.services.ProductService;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;
    //@Autowiredprivate Mapp
    
    //create
    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto)
    {
        CategoryDto categoryDto2=categoryService.createCategory(categoryDto);
        return new ResponseEntity<>(categoryDto2,HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(
        @PathVariable String categoryId,
        @RequestBody CategoryDto categoryDto)
    {
        CategoryDto updatedCategory=categoryService.updateCategory(categoryDto, categoryId);
        return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponseMessage> deleteCategory(@PathVariable String categoryId)
    {
        categoryService.deleteCategory(categoryId);
        ApiResponseMessage responseMessage= ApiResponseMessage.builder().message("Category is deleted Successfully").status(HttpStatus.OK).success(true).build();
        return new ResponseEntity<>(responseMessage,HttpStatus.OK);
    }
    //get all
    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAll()
    {
        List<CategoryDto>categoryDtos =categoryService.getAll();
        return new ResponseEntity<>(categoryDtos,HttpStatus.OK);

    }

    //get single
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> getSingle(@PathVariable String categoryId)
    {
        CategoryDto categoryDto=categoryService.getCategoryById(categoryId);
        return new ResponseEntity<>(categoryDto,HttpStatus.OK);
    }

    //creating product with category
    @PostMapping("/{categoryId}/products")
    public ResponseEntity<ProductDto> createProductWithCategory(@PathVariable("categoryId") String categoryId,@RequestBody ProductDto productDto)
    {
        ProductDto productDto2=productService.createWithCategory(productDto, categoryId);
        return new ResponseEntity<>(productDto2,HttpStatus.CREATED);
    }

    //updating category of the product
    @PutMapping("/{categoryId}/products/{productId}")
    public ResponseEntity<ProductDto>updateCategoryOfProduct(@PathVariable String categoryId,@PathVariable String productId)
    {
       ProductDto productDto= productService.updateCategory(productId, categoryId);
       return new ResponseEntity<>(productDto,HttpStatus.OK);
    }

    //get products of categories
    @GetMapping("/{categoryId}/product")
    public ResponseEntity<List<ProductDto>> getProductOfCategory(@PathVariable String categoryId)
    {
        List<ProductDto> productDtos=productService.getAllOfCategory(categoryId);
        return new ResponseEntity<>(productDtos,HttpStatus.OK);

    }
}
