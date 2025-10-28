package com.lcwd.electronic.store.validate;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, })
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ImageNameValidator.class)
public @interface  ImageNameValid {
    
    //error message
    String message() default "Image name is not valid !!";
    //represent group of constraints
	Class<?>[] groups() default { };

    //additional information about annotation
	Class<? extends Payload>[] payload() default { };
}
