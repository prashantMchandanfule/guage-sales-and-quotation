package com.lcwd.electronic.store.services;

import java.util.List;

import com.lcwd.electronic.store.dtos.ProductDto;

public interface ProductService {
    //create

    ProductDto create(ProductDto productDto);
    //update
    ProductDto update(ProductDto productDto,String productId);
    //delete
    void delete(String productId);
    //get single
    ProductDto get(String productId);
    //get all
    List<ProductDto>getAll();
    //get all :live
    List<ProductDto>getAllLive();
    //search product
    List<ProductDto> searchByTitle(String subTitle);

    //create product with category
    ProductDto createWithCategory(ProductDto productDto,String categoryId);
    
    //update category of product
    ProductDto updateCategory(String productId,String categoryId);
    
    //get all product of given category
    List<ProductDto> getAllOfCategory(String categoryId);
    
    //other

    
}
