package com.ecommerce.petstore.annotation;

import com.ecommerce.petstore.validator.PetCodeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PetCodeValidator.class)
@Documented
public @interface PetCode {
    String message() default  "Mã thú cưng: Bắt buộc phải bắt đầu bằng chữ \"PET_\"";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
