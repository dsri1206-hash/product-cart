package com.Firstproject.ProductApi.Service;

import com.Firstproject.ProductApi.Model.Product;
import com.Firstproject.ProductApi.ProductRepository.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class Productservice {
    private final ProductRepo Repo;

    public Productservice(ProductRepo repo) {
        Repo = repo;
    }

    public List<Product> getAllProduct() {
        return Repo.findAll();
    }

    public Product CreateProduct(Product Details, MultipartFile imagefile) throws IOException {
        Details.setImageName(imagefile.getOriginalFilename());
        Details.setImageType(imagefile.getContentType());
        Details.setImageData(imagefile.getBytes());
        return Repo.save(Details);
    }

    public List<Product> getByCategory(String category) {
        return Repo.findByCategory(category);
    }

    public Optional<Product> getimage(int id) {
        return Repo.findById(id);
    }

    public Optional<Product> getById(int id) {
        return Repo.findById(id);
    }

    public List<Product> searchkeyword(String keyword) {
        return Repo.searchByKeyword(keyword);
    }

    public Product update(Product updateDetail,MultipartFile image) throws IOException {
        updateDetail.setImageName(image.getOriginalFilename());
        updateDetail.setImageType(image.getContentType());
        updateDetail.setImageData(image.getBytes());
        return Repo.save(updateDetail);
    }

    public void delete(int id) {
         Repo.deleteById(id);
    }
}
