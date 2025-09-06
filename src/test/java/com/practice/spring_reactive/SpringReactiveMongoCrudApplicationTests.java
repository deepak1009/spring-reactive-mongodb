package com.practice.spring_reactive;

import com.practice.spring_reactive.controller.ProductController;
import com.practice.spring_reactive.dto.ProductDTO;
import com.practice.spring_reactive.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;

@RunWith(SpringRunner.class)
@WebFluxTest(ProductController.class)
class SpringReactiveMongoCrudApplicationTests {

	@Autowired
	private WebTestClient testClient;

	@MockitoBean
	private ProductService service;

	@Test
	public void addProductTest(){
		Mono<ProductDTO> productDTOMono = Mono.just(new ProductDTO("102","chips",10,5));
		when(service.saveProduct(productDTOMono)).thenReturn(productDTOMono);

		testClient.post().uri("/products/saveProduct")
				.body(Mono.just(productDTOMono),ProductDTO.class)
				.exchange()
				.expectStatus()
				.isOk();
	}

	@Test
	public void getAllProductsTest(){
		Flux<ProductDTO> productDTOFlux = Flux.just(new ProductDTO("102","chips",10,5),
				new ProductDTO("103","badminton",12,50));

		when(service.getProducts()).thenReturn(productDTOFlux);

		Flux<ProductDTO> responseBody = testClient.get().uri("/products/allProducts")
				.exchange()
				.expectStatus()
				.isOk()
				.returnResult(ProductDTO.class)
				.getResponseBody();

		StepVerifier.create(responseBody)
				.expectSubscription()
				.expectNext(new ProductDTO("102","chips",10,5))
				.expectNext(new ProductDTO("103","badminton",12,50))
				.verifyComplete();
	}

	@Test
	public void getProductByIdTest(){
		Mono<ProductDTO> productDTOMono = Mono.just(new ProductDTO("102","chips",10,5));

		when(service.getProductById(any())).thenReturn(productDTOMono);

		Flux<ProductDTO> responseBody = testClient.get().uri("/products/getProduct/102")
				.exchange()
				.expectStatus()
				.isOk()
				.returnResult(ProductDTO.class)
				.getResponseBody();

		StepVerifier.create(responseBody)
				.expectSubscription()
				.expectNextMatches(p->p.getName().equals("chips"))
				.verifyComplete();
	}

	@Test
	public void updateProductTest(){
		Mono<ProductDTO> productDTOMono = Mono.just(new ProductDTO("102","chips",10,5));

		when(service.updateProduct(productDTOMono,"102")).thenReturn(productDTOMono);

		testClient.put().uri("/products/updateProduct/102")
				.body(Mono.just(productDTOMono),ProductDTO.class)
				.exchange()
				.expectStatus()
				.isOk();
	}

	@Test
	public void deleteProductTest(){
		given(service.deleteProductById(any())).willReturn(Mono.empty());

		testClient.delete().uri("/products/deleteProduct/102")
				.exchange()
				.expectStatus()
				.isOk();
	}

}
