package com.Firstproject.ProductApi.Service;
import com.Firstproject.ProductApi.Model.Cart;
import com.Firstproject.ProductApi.Model.Dto.CartRequestDto;
import com.Firstproject.ProductApi.Model.Dto.CartResponseDto;
import com.Firstproject.ProductApi.Model.Product;
import com.Firstproject.ProductApi.ProductRepository.CartRepo;
import com.Firstproject.ProductApi.ProductRepository.ProductRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class Cartservice {
    private final CartRepo CartRepo;
    private final ProductRepo ProductRepo;


    public Cartservice(CartRepo cartRepo, ProductRepo productRepo) {
        CartRepo = cartRepo;
        ProductRepo = productRepo;
    }

    public CartResponseDto addcart(CartRequestDto cartdata) throws Exception {
        Product product = ProductRepo.findById(cartdata.productid())
                .orElseThrow(() -> new Exception("product not found"));
        // check if available stock is more than 0
        // if yes then minus the quantity you added in the cart
        // else throw an error out of stock

        Cart savedata;
        if (product.getStockQuantity() >= 0) {
            if (product.getStockQuantity() < cartdata.quantity()) {
                throw new Exception("stock not available");
            }
            product.setStockQuantity(product.getStockQuantity() - cartdata.quantity());
            ProductRepo.save(product);
            Cart cart = new Cart();
            cart.setQuantity(cartdata.quantity());
            cart.setProduct(product);
            cart.setData(LocalDate.now());
            savedata = CartRepo.save(cart);
        } else {

            throw new Exception();
        }
        CartResponseDto newrepo= new CartResponseDto(
                savedata.getId().intValue(),
                savedata.getQuantity(),
                savedata.getProduct().getName());

        return newrepo;
    }
    
}

