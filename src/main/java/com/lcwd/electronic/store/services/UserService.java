package com.lcwd.electronic.store.services;

import java.util.List;

import org.apache.catalina.User;

import com.lcwd.electronic.store.dtos.UserDto;

public interface UserService {
    
    //create user
    UserDto createUser(UserDto user);

    //update user
    UserDto updateUser(UserDto user, String userId);
    //delete user
    void deleteUser(String userId);
    //get single user by id
    UserDto getUserById(String userId);

    //get all user
    List<UserDto> getAllUser(int pageNumber, int pageSize ,String sortBy, String sortDir);   
    //get user by email
    UserDto getUserByEmail(String email);
    //search user
    List<UserDto> searchUser(String keyword);

    //other user specific features

}
