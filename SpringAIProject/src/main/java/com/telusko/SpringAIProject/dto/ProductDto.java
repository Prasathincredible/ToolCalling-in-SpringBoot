package com.telusko.SpringAIProject.dto;

import lombok.Data;


public record ProductDto(
        String name,
        String  description,
        Double price
) {
}
