package com.practice.spring_reactive.service;

import com.practice.spring_reactive.dto.ProductDTO;
import com.practice.spring_reactive.repo.ProductRepo;
import com.practice.spring_reactive.util.AppUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Range;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public Flux<ProductDTO> getProducts(){
        return repo.findAll().map(AppUtils::entityToDTO);
    }

    public Mono<ProductDTO> getProductById(String id){
        return repo.findById(id).map(AppUtils::entityToDTO);
    }

    public Flux<ProductDTO> getProductInRange(double min, double max){
        return repo.findByPriceBetween(Range.closed(min, max));
    }

    public Mono<ProductDTO> saveProduct(Mono<ProductDTO> productDTOMono){
        return productDTOMono.map(AppUtils::dtoToEntity)
                .flatMap(repo::insert)
                .map(AppUtils::entityToDTO);
    }

    public Mono<ProductDTO> updateProduct(Mono<ProductDTO> productDTOMono, String id){
        System.out.println("service method called....");
        return repo.findById(id)
                .flatMap(p-> productDTOMono.map(AppUtils::dtoToEntity))
                .doOnNext(e->e.setId(id))
                .flatMap(repo::save)
                .map(AppUtils::entityToDTO);
    }

    public Mono<Void> deleteProductById(String id){
        return repo.deleteById(id);
    }
}
