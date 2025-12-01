package com.Firstproject.ProductApi.Controller;

import com.Firstproject.ProductApi.Model.Cart;
import com.Firstproject.ProductApi.Model.Product;
import com.Firstproject.ProductApi.Service.Cartservice;
import com.Firstproject.ProductApi.Service.Productservice;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RestControllerAdvice
@RequestMapping("/api")
@CrossOrigin("*")
public class Productcontroller {
    private final Productservice Service;
    public Productcontroller(Productservice service) {
        Service = service;
    }
    @GetMapping("/product")
    public List<Product> getAllProduct()
    {
        return Service.getAllProduct();
    }
    @PostMapping("/Create-Product")
    public Product CreateProduct(@RequestPart Product ProductDetail, @RequestPart MultipartFile imagefile)
    {
        try {
            return Service.CreateProduct(ProductDetail ,imagefile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/image/{id}")
    public byte[] getimage(@PathVariable int id)
    {
      Optional<Product> image=  Service.getimage(id);
        return image.get().getImageData();
    }
    @GetMapping("/Category/{category}")
    public List<Product> getByCategory(@PathVariable String category)
    {
        return Service.getByCategory(category);
    }
    @GetMapping("/product/{id}")
    public Optional<Product> getByid(@PathVariable int id)
    {
        return Service.getById(id);
    }
    @GetMapping("/product/search")
    public List<Product> serachkeyword(@RequestParam String keyword)
    {
        return Service.searchkeyword(keyword);
    }
    @PutMapping("/product/update")
        public Product  update(@RequestPart Product updateDetail,@RequestPart MultipartFile image)
        {
            try {
                return Service.update(updateDetail,image);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    @DeleteMapping("/product/{id}")
    public String delete(@PathVariable int id)
    {
        Service.delete(id);
        return "Deleted";
    }

}
