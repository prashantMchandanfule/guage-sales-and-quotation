package com.lcwd.electronic.store.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;

import com.lcwd.electronic.store.dtos.ApiResponseMessage;
import com.lcwd.electronic.store.dtos.ImageResponseMessage;
import com.lcwd.electronic.store.dtos.ProductDto;
import com.lcwd.electronic.store.dtos.UserDto;
import com.lcwd.electronic.store.services.FileService;
import com.lcwd.electronic.store.services.ProductService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;


@RestController
@RequestMapping("/products")
public class ProductController {
    
    @Autowired
    ProductService productService;

    @Autowired
    ModelMapper mapper;

    @Autowired
    private FileService fileService;
 
    @Value("${product.image.path}")
    private String imagePath;


    //create
    @PostMapping()
    public ResponseEntity<ProductDto> create(@RequestBody ProductDto productDto)
    {
        ProductDto productDto2=productService.create(productDto);
        return new ResponseEntity<>(productDto2,HttpStatus.CREATED);
    }


    //update
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDto> update(@RequestBody ProductDto productDto,@PathVariable String productId)
    {
        ProductDto productDto2=productService.update(productDto, productId);
        return new ResponseEntity<>(productDto2,HttpStatus.OK);
    }
    //delete
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponseMessage> delete(@PathVariable String productId)
    {
        productService.delete(productId);
        ApiResponseMessage apiResponseMessage=new ApiResponseMessage();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    //get single
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getSingle(@PathVariable String productId)
    {
        ProductDto productDto=productService.get(productId);
        return new ResponseEntity<>(productDto,HttpStatus.OK);
    }


    //get all
    @GetMapping()
    public ResponseEntity<List<ProductDto>> getAll()
    {
        List<ProductDto>productDtos=productService.getAll();
        return new ResponseEntity<>(productDtos,HttpStatus.OK);
    }

    //get all live
    @GetMapping("/allLive")
    public ResponseEntity<List<ProductDto>> getAllLive()
    {
        List<ProductDto>productDto2=productService.getAllLive();
        return new ResponseEntity<>(productDto2,HttpStatus.OK);
    }


    //search all
    @GetMapping("/search/{query}")
    public ResponseEntity<List<ProductDto>> search(@PathVariable String query)
    {
        List<ProductDto>productDtos=productService.searchByTitle(query);
        return new ResponseEntity<>(productDtos,HttpStatus.OK);

    }

    //upload image
    @PostMapping("/image/{productId}")
    public ResponseEntity<ImageResponseMessage>uploadProductImage(@PathVariable String productId,@RequestParam("productImage") MultipartFile image)
    {
        String fileName=fileService.uploadFile(imagePath,image);
        ProductDto productDto=productService.get(productId);
        productDto.setProductImageName(fileName);
        productService.update(productDto, productId);

        ImageResponseMessage responseMessage=ImageResponseMessage.builder().imageName(fileName).success(true).status(HttpStatus.CREATED).build();
        return new ResponseEntity<>(responseMessage,HttpStatus.OK);
    }

    //serve image
    @GetMapping(value="/image/{productId}")
    public void serveUserImage(@PathVariable String productId, HttpServletResponse response) throws IOException {
    ProductDto productDto = productService.get(productId);

    // get image as InputStream
    InputStream resource = fileService.getResource(imagePath, productDto.getProductImageName());

    // set content type to image/jpeg
    response.setContentType(MediaType.IMAGE_JPEG_VALUE);

    // copy the stream to HTTP response
    StreamUtils.copy(resource, response.getOutputStream());
    }



}
