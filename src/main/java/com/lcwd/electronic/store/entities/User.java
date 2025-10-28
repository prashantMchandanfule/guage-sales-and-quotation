package com.lcwd.electronic.store.entities;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "users")
public class User {
    
    @Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String userId;
    @Column(name = "user_name",nullable = false,length = 100)
    private String name;
    @Column(name = "user_email",nullable = false,length = 100,unique = true)
    private String email;
    @Column(name = "user_password",nullable = false,length = 100)
    private String password;
    private String gender;
    @Column(length = 1500)
    private String about;

    @Column(name = "user_image_name")
    private String imageName;
}
