package io.pragra.jpanov;

import io.pragra.jpanov.entity.Product;
import io.pragra.jpanov.service.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class JpaNovApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(JpaNovApplication.class, args);
//        ProductService bean = context.getBean(ProductService.class);
//        Product product = new Product(13L, "Tablet", 200.0, "1234");
//        bean.saveProduct(product);
////        bean.getAllProduct().forEach(System.out::println);
////        bean.findProdById(11L).ifPresent(System.out::println);
//        bean.findProdByName("Iphone").ifPresent(System.out::println);
//
////        save -> creating and updating

    }

}
