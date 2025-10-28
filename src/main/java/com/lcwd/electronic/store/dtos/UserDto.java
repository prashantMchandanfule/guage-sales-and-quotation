package com.lcwd.electronic.store.dtos;

import com.lcwd.electronic.store.validate.ImageNameValid;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    private String userId;
    //@Column(name = "user_name",nullable = false,length = 100)
    @Size(min = 4,message = "Name must be min of 4 characters")
    private String name;
    //@Column(name = "user_email",nullable = false,length = 100,unique = true)
    
    //@Email(message = "Email address is not valid!!")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$", message = "Email address is not valid"  ) 
    private String email;
    //@Column(name = "user_password",nullable = false,length = 100)
    
    @NotBlank(message = "Password is required")
    private String password;
    
    @Size(min = 3, max = 6, message = "Gender must be min 3 and max 6 characters"   )
    private String gender;
    //@Column(length = 1500)
    
    @NotBlank(message = "About section is required")
    private String about;

    //@Column(name = "user_image_name")
    //@NotBlank(message = "Image name is required")
    @ImageNameValid
    private String imageName;

    //@Pattern and @CustomValidation can be added later for more specific validations
}
