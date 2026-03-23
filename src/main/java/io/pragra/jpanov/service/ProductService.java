package io.pragra.jpanov.service;

import io.pragra.jpanov.entity.Product;
import io.pragra.jpanov.repository.ProductRepo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    ProductRepo repo;

    public ProductService(ProductRepo repo) {
        this.repo = repo;
    }


    public void saveProduct(Product product) {
        repo.save(product); // save -> writing data to DB
    }


    public List<Product> getAllProduct() {
        return repo.findAll();
    }

    public Optional<Product> findProdById(Long id){
       return repo.findById(id);
    }

    public Optional<Product> findProdByName(String name){
       return repo.findProductByProductName(name);
    }




/*   Optional class in java 8

Optional may or may not have a value ..
if


 */


}
