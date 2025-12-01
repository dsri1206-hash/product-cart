package com.Firstproject.ProductApi.Model.Dto;

public record CartResponseDto(
        int cartId,
        int quantity,
        String productName

) {
}
