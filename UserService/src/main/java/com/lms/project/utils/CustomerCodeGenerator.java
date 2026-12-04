package com.lms.project.utils;

import org.springframework.stereotype.Component;

@Component
public class CustomerCodeGenerator {

    public String generateCustomerCode(Long userId) {

        return String.format("CUS%06d", userId);

    }

}