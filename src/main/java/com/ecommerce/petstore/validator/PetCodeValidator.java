package com.ecommerce.petstore.validator;

import com.ecommerce.petstore.annotation.PetCode;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PetCodeValidator implements ConstraintValidator<PetCode, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }
        return value.startsWith("PET_");
    }
}
