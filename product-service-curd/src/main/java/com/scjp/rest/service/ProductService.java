package com.scjp.rest.service;

import com.scjp.rest.entity.Product;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Consumes("application/json")
@Produces("application/json")
@Path("/productservice")
public interface ProductService {
	
	@Path("/products")
	@GET
    List<Product> getProducts();
	
	@Path("/products/{id}")
	@GET
	Product getProduct(@PathParam("id") int id);
	
	@Path("/products")
	@POST
    Response createProduct(Product product);
	
	@Path("/products")
	@PUT
	Response updateProduct(Product product);

	@Path("/products/{id}")
	@DELETE
	Response deleteProduct(@PathParam("id") int id);

}