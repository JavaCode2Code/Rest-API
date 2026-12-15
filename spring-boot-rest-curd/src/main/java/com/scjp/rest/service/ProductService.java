package com.scjp.rest.service;

import com.scjp.rest.entity.Product;
import com.scjp.rest.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductService  {

	@Autowired
    ProductRepository repository;

@GetMapping("/products")
	public ResponseEntity<List<Product>> getProducts() {

	return ResponseEntity.ok(repository.findAll());
	}

@GetMapping("/products/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable("id") int id) {

	return repository.findById(id)
			.map(ResponseEntity::ok)
			.orElseGet(() -> ResponseEntity.notFound().build());
	}

@PostMapping("/products")
	public ResponseEntity<Product> createProduct(@RequestBody Product product) {
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(product));

	}

   @PutMapping("/products")
	public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
		return ResponseEntity.ok(repository.save(product));

	}

	@PatchMapping("/products/{id}")
	public ResponseEntity<Product> patchProduct(@PathVariable int id, @RequestBody ProductPatchRequest patch) {
		return repository.findById(id)
				.map(product -> {
					if (patch.getName() != null) {
						product.setName(patch.getName());
					}
					if (patch.getDescription() != null) {
						product.setDescription(patch.getDescription());
					}
					if (patch.getPrice() != null) {
						product.setPrice(patch.getPrice());
					}
					return ResponseEntity.ok(repository.save(product));
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

@DeleteMapping("/products/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}