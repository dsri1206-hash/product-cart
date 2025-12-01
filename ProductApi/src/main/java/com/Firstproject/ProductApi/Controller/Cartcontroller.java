package com.Firstproject.ProductApi.Controller;

import com.Firstproject.ProductApi.Model.Cart;
import com.Firstproject.ProductApi.Model.Dto.CartRequestDto;
import com.Firstproject.ProductApi.Model.Dto.CartResponseDto;
import com.Firstproject.ProductApi.Model.Product;
import com.Firstproject.ProductApi.Service.Cartservice;
import org.springframework.web.bind.annotation.*;

@RestController
@RestControllerAdvice
@RequestMapping("/api")
@CrossOrigin("*")
public class Cartcontroller {
    private final Cartservice CartService;

    public Cartcontroller(Cartservice cartService) {

        CartService = cartService;
    }

    @PostMapping("/addToCart")
    public CartResponseDto addCart(@RequestBody CartRequestDto cartdata)
    {
        try {
            // create one request dto - it should have productid and quantity
            // create one response dto - it should have cart id, quantity, product name
            return CartService.addcart(cartdata);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
