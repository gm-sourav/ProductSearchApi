package com.SearchAPI.Search.API;


import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/api/products")

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductRepository repo, ProductService productService) {
        this.productService = productService;


    }
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/searchById")
    public Product searchById(@RequestParam int id) {
        return productService.getProductById(id);
    }

    @GetMapping("/searchByName")
    public Product searchByName(@RequestParam String name) {
        return productService.getProductByName(name);
    }


}
