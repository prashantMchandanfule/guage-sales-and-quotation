package com.lcwd.electronic.store.services.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.lcwd.electronic.store.entities.Category;
 

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.electronic.store.dtos.CategoryDto;
import com.lcwd.electronic.store.dtos.ProductDto;
import com.lcwd.electronic.store.entities.Product;
import com.lcwd.electronic.store.exceptions.ResourceNotFoundException;
import com.lcwd.electronic.store.repositories.CategoryRepository;
import com.lcwd.electronic.store.repositories.ProductRepository;
import com.lcwd.electronic.store.services.ProductService;


@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ProductDto create(ProductDto productDto) {

        String productId=UUID.randomUUID().toString();
        productDto.setProductId(productId);
        Product product=mapper.map(productDto,Product.class);
        productRepository.save(product);
        return mapper.map(product,ProductDto.class);
    }

    @Override
    public ProductDto update(ProductDto productDto, String productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException());
        product.setTitle(productDto.getTitle());
        product.setStock(productDto.isStock());
        product.setQuantity(productDto.getQuantity());
        product.setPrice(productDto.getPrice());
        product.setDiscountedPrice(productDto.getDiscountedPrice());
        product.setDescription(productDto.getDescription());
        product.setProductImageName(productDto.getProductImageName());
        productRepository.save(product);
        return mapper.map(product,ProductDto.class);
    }

    @Override
    public void delete(String productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product with this id is not present"));
        productRepository.delete(product);
    }

    @Override
    public ProductDto get(String productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product with given is not present!"));
        return mapper.map(product, ProductDto.class);
    }

    @Override
    public List<ProductDto> getAll() {
        List<Product> products=productRepository.findAll();
        List<ProductDto>productDtos=new ArrayList<>();
        for (Product product : products) {
            ProductDto p=mapper.map(product, ProductDto.class);
            productDtos.add(p);
        }
        return productDtos;
    }

    @Override
    public List<ProductDto> getAllLive() {
        List<Product>products=productRepository.findByLive(true);
        List<ProductDto>productDtos=new ArrayList<>();
        for (Product product : products) {
            ProductDto p=mapper.map(product, ProductDto.class);
            productDtos.add(p);
        }
        return productDtos;

    }

    @Override
    public List<ProductDto> searchByTitle(String subTitle) {
        List<Product>products=productRepository.findByTitleContaining(subTitle);
        List<ProductDto>productDtos=new ArrayList<>();
        for (Product product : products) {
            ProductDto p=mapper.map(product, ProductDto.class);
            productDtos.add(p);
        }
        return productDtos;
        
    }

    @Override
    public ProductDto createWithCategory(ProductDto productDto, String categoryId) {
        
        //fetch the category
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category with given Id is not found!!"));
        CategoryDto categoryDto=mapper.map(category, CategoryDto.class);
        String productId=UUID.randomUUID().toString();
        productDto.setProductId(productId);
        productDto.setCategory(categoryDto);
        Product product=mapper.map(productDto,Product.class);
        productRepository.save(product);
        return mapper.map(product,ProductDto.class);

    }

    @Override
    public ProductDto updateCategory(String productId, String categoryId) {
        //product fetch
        Product product=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Prodct not fount!!"));
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found!"));
        product.setCategory(category);
        Product savedProduct=productRepository.save(product);

        return mapper.map(savedProduct, ProductDto.class);
        
    }

    @Override
    public List<ProductDto> getAllOfCategory(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("category of given id is not present"));
        List<Product> products=productRepository.findByCategory(category);
        List<ProductDto>productDtos=new ArrayList<>();
        for (Product product : products) {
            ProductDto p=mapper.map(product, ProductDto.class);
            productDtos.add(p);
        }
        return productDtos;
    }
    
}
