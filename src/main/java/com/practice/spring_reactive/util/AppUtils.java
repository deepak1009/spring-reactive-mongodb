package com.practice.spring_reactive.util;

import com.practice.spring_reactive.dto.ProductDTO;
import com.practice.spring_reactive.entity.Product;
import org.springframework.beans.BeanUtils;

public class AppUtils {

    public static ProductDTO entityToDTO(Product product){
        ProductDTO productDTO = new ProductDTO();
        BeanUtils.copyProperties(product, productDTO);

        return productDTO;
    }

    public static Product dtoToEntity(ProductDTO productDTO){
        Product product = new Product();
        BeanUtils.copyProperties(productDTO,product);

        return product;
    }
}
