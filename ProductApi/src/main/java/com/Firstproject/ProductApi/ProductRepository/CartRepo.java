package com.Firstproject.ProductApi.ProductRepository;

import com.Firstproject.ProductApi.Model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepo extends JpaRepository<Cart,Integer> {
}
