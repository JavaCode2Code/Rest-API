package com.scjp.rest.service;

import com.scjp.rest.entity.Product;
import com.scjp.rest.repo.ProductRepository;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ProductServiceImpl implements ProductService {

	@Autowired
    ProductRepository repository;

	@Override
	public List<Product> getProducts() {
		return repository.findAll();
	}

	@Override
	public Product getProduct(int id) {
		return repository.findById(id).get();
	}

	@Override
	public Response createProduct(Product product) {
		Product savedProduct = repository.save(product);
		return Response.ok(savedProduct).build();
	}

	@Override
	public Response updateProduct(Product product) {
		Product savedProduct = repository.save(product);
		return Response.ok(savedProduct).build();
	}

	@Override
	public Response deleteProduct(int id) {
		if (!repository.existsById(id)) {
			return Response.status(Response.Status.NOT_FOUND).build();
		}

		repository.deleteById(id);
		return Response.noContent().build();
	}

}