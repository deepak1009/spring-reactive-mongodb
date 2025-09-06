package com.practice.spring_reactive.controller;

import com.practice.spring_reactive.dto.ProductDTO;
import com.practice.spring_reactive.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/allProducts")
    public Flux<ProductDTO> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/getProduct/{id}")
    public Mono<ProductDTO> getProductById(@PathVariable String id){
        return service.getProductById(id);
    }

    @GetMapping("/getProduct/product-range")
    public Flux<ProductDTO> getProductInRange(@RequestParam("min") double min, @RequestParam("max") double max){
        return service.getProductInRange(min,max);
    }

    @PostMapping("/saveProduct")
    public Mono<ProductDTO> saveProduct(@RequestBody Mono<ProductDTO> productDTOMono){
        System.out.println("controller method called....");
        return service.saveProduct(productDTOMono);
    }

    @PutMapping("/updateProduct/{id}")
    public Mono<ProductDTO> updateProduct(@RequestBody Mono<ProductDTO> productDTOMono, @PathVariable String id){
        return service.updateProduct(productDTOMono, id);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public Mono<Void> deleteProductById(@PathVariable String id){
        return service.deleteProductById(id);
    }
}
