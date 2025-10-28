package com.lcwd.electronic.store.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwd.electronic.store.entities.Category;
import com.lcwd.electronic.store.entities.Product;

public interface ProductRepository extends JpaRepository<Product,String>{
    
    //search
    List<Product> findByTitleContaining(String subTitle);

    List<Product> findByLive(boolean live);

    List<Product> findByCategory(Category category);

    //other method
}
