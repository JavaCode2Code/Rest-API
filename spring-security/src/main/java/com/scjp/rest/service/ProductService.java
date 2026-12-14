package com.scjp.rest.service;

import com.scjp.rest.model.Product;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

import java.util.List;


@Path("/productservice")
public interface ProductService {

    @GET
    @Path("/products")
    List<Product> getProducts();

    @POST
    @Path("/products")
    long addProduct(Product product);

}