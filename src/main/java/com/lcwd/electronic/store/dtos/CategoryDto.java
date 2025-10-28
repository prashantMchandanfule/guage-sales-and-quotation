package com.lcwd.electronic.store.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {
    @NotBlank
    private String CategoryId;
    @NotBlank(message="Title cannot be blank")
    @Size(min=4, max=100, message="Title must be between 4 and 100 characters")
    private String Title;
    
    @NotBlank(message="Description cannot be blank")
    private String Description;

    @NotBlank(message="Cover Image cannot be blank")
    private String CoverImage;
}
