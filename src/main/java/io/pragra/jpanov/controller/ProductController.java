package io.pragra.jpanov.controller;


import io.pragra.jpanov.entity.Product;
import io.pragra.jpanov.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/allProducts")
    public List<Product> findAll(){
       return service.getAllProduct();
    }


    @GetMapping("/getById/{id}")
    public Optional<Product> findById(@PathVariable Long id){
        return  service.findProdById(id);
    }


    @PostMapping("/saveProduct")
    public void saveProduct(Product product){
        service.saveProduct(product);
    }

    @GetMapping("/hello")
    public String helloWorld(){
        return "Hello world";
    }


}
