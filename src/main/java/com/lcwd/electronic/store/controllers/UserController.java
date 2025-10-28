package com.lcwd.electronic.store.controllers;

import java.io.File;
import java.io.InputStream;
import java.util.List;

import javax.print.attribute.standard.Media;


import org.hibernate.validator.cfg.defs.pl.REGONDef;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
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
import org.springframework.core.io.Resource;
import org.springframework.util.StreamUtils;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;

import java.io.IOException;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.lcwd.electronic.store.dtos.ApiResponseMessage;
import com.lcwd.electronic.store.dtos.ImageResponseMessage;
import com.lcwd.electronic.store.dtos.UserDto;
import com.lcwd.electronic.store.entities.User;

import com.lcwd.electronic.store.services.FileService;
import com.lcwd.electronic.store.services.UserService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserService userService;

    @Autowired
    private FileService fileService;

    @Value("${user.profile.image.path}")
    private String imageUploadPath;

    private Logger logger = LoggerFactory.getLogger(UserController.class);
    //create
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto)
    {
        UserDto userDto2=userService.createUser(userDto);
        return new ResponseEntity<>(userDto2,HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable("userId") String userId,@Valid @RequestBody UserDto userDto)
    {
        UserDto updatedUser=userService.updateUser(userDto, userId);
        return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    }


    //delete
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponseMessage> deleteUser(@PathVariable("userId") String userId) {
    userService.deleteUser(userId);
    ApiResponseMessage message = ApiResponseMessage.builder()
            .message("User Deleted Successfully")
            .success(true)
            .status(HttpStatus.OK)
            .build();
    return new ResponseEntity<>(message, HttpStatus.OK);
}
    //get all
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers(
        @RequestParam(value ="pageNumber",defaultValue="0",required=false) Integer pageNumber,
        @RequestParam(value = "pageSize",defaultValue = "10",required = false) Integer pageSize,
        @RequestParam(value = "sortBy",defaultValue = "name",required = false) String sortBy,
        @RequestParam(value = "sortDir",defaultValue = "ASC",required = false) String sortDir

    )
    {
        return new ResponseEntity<>(userService.getAllUser(pageNumber,pageSize,sortBy,sortDir),HttpStatus.OK);
    }

    //get single
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUser(@PathVariable String userId)
    {
        UserDto userDto=userService.getUserById(userId);
        return new ResponseEntity<>(userDto,HttpStatus.OK);
    }

    //get by email
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable String email)
    {
        UserDto userDto=userService.getUserByEmail(email);
        return new ResponseEntity<>(userDto,HttpStatus.OK);

    }
    //search user
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<UserDto>>getUserByName(@PathVariable String keyword)
    {
        List<UserDto> userDtos=userService.searchUser(keyword);
        return new ResponseEntity<>(userDtos,HttpStatus.OK);
    }


    //upload user image
    @PostMapping("/image/{userId}")
    public ResponseEntity<ImageResponseMessage> uploadUserImage(@RequestParam("userImage") MultipartFile image, @PathVariable String userId)
    {
        String imageName=fileService.uploadFile(imageUploadPath, image);

        UserDto user=userService.getUserById(userId);
        user.setImageName(imageName);
        userService.updateUser(user, userId);

        ImageResponseMessage responseMessage=ImageResponseMessage.builder().imageName(imageName).success(true).status(HttpStatus.CREATED).build();

        return new ResponseEntity<>(responseMessage,HttpStatus.CREATED);
        
    }

    //serve user image
    @GetMapping("/image/{userId}")
    public void serveUserImage(@PathVariable String userId, HttpServletResponse response) throws IOException {
    UserDto user = userService.getUserById(userId);
    logger.info("User image name : {}", user.getImageName());

    // get image as InputStream
    InputStream resource = fileService.getResource(imageUploadPath, user.getImageName());

    // set content type to image/jpeg
    response.setContentType(MediaType.IMAGE_JPEG_VALUE);

    // copy the stream to HTTP response
    StreamUtils.copy(resource, response.getOutputStream());
    }


}
