package com.cjmall.commonutils.valid;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.HashSet;
import java.util.Set;

/**
 * @author cj180
 */
public class ListValueConstraintValidator implements ConstraintValidator<ListValue, Byte> {

    private final Set<Byte> set = new HashSet<>();

    @Override
    public void initialize(ListValue constraintAnnotation) {
        byte[] values = constraintAnnotation.vals();
        for (byte val : values) {
            set.add(val);
        }

        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Byte aByte, ConstraintValidatorContext constraintValidatorContext) {
        return set.contains(aByte);
    }

}
