package com.lcwd.electronic.store.validate;

import java.util.logging.Logger;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ImageNameValidator implements ConstraintValidator<ImageNameValid, String> {

    private Logger logger = Logger.getLogger(ImageNameValidator.class.getName());

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        
        logger.info("Image Name Validaton is running....");
        
        if(value.isBlank())
        {
            return false;
        }
        else {
            return true;
        }
    }

}
