package com.scjp.jersey.ws;

import com.scjp.jersey.model.Product;
import com.scjp.jersey.model.Products;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Path("/products")
public class ProductResource {
    private static Map<Integer, Product> DB = new HashMap<>();

    static {
        Product product1 = new Product();
        product1.setId(1);
        product1.setName("Mac Book Pro");
        product1.setDescription("Awesome");
        product1.setPrice(1000);

        Product product2 = new Product();
        product2.setId(2);
        product2.setName("Samsung");
        product2.setDescription("Awesome");
        product2.setPrice(800);

        DB.put(product1.getId(), product1);
        DB.put(product2.getId(), product2);
    }

    @GET
    @Produces("application/json")
    public Products getProducts() {
        Products products = new Products();
        products.setProducts(new ArrayList<>(DB.values()));
        return products;
    }

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public Response createProduct(Product product) {
        if (product.getName() == null || product.getPrice() == 0) {
            return Response.status(400).entity("Please set all the mandatory fields").build();
        }
        product.setId(DB.values().size() + 1);
        DB.put(product.getId(), product);
        return Response.status(201).entity(product).build();
    }

    @GET
    @Path("/{id}")
    @Produces("application/json")
    public Response getProduct(@PathParam("id") int id) {
        Product product = DB.get(id);
        if (product == null) {
            return Response.status(404).build();
        }
        return Response.status(200).entity(product).build();
    }


    @PUT
    @Path("/{id}")
    @Consumes("application/json")
    @Produces("application/json")
    public Response updateProduct(@PathParam("id") int id, Product product) {
        if (product == null || product.getName() == null || product.getPrice() == 0) {
            return Response.status(400).entity("Please set all the mandatory fields").build();
        }
        if (!DB.containsKey(id)) {
            return Response.status(404).build();
        }
        product.setId(id);
        DB.put(id, product);
        return Response.status(200).entity(product).build();
    }

    @DELETE
    @Path("/{id}")
    @Produces("application/json")
    public Response delete(@PathParam("id") int id) {
        Product product = DB.get(id);
        if (product != null) {
            DB.remove(product.getId());
            return Response.status(200).build();
        }
        return Response.status(404).build();
    }

    @PATCH
    @Path("/{id}")
    @Consumes("application/json")
    @Produces("application/json")
    public Response patchProduct(@PathParam("id") int id, Product changes) {
        Product product = DB.get(id);
        if (product == null) {
            return Response.status(404).build();
        }
        if (changes == null) {
            return Response.status(400).entity("Request body is required").build();
        }

        if (changes.getName() != null) {
            product.setName(changes.getName());
        }
        if (changes.getDescription() != null) {
            product.setDescription(changes.getDescription());
        }
        if (changes.getPrice() != 0) {
            product.setPrice(changes.getPrice());
        }
        return Response.status(200).entity(product).build();
    }


    @HEAD
    @Path("/{id}")
    @Produces("application/json")
    public Response headProduct(@PathParam("id") int id) {
        return DB.containsKey(id) ? Response.ok().build() : Response.status(404).build();
    }

    @OPTIONS
    @Path("/{id}")
    @Produces("application/json")
    public Response optionsProduct() {
        return Response.ok().allow("GET", "PUT", "PATCH", "DELETE", "HEAD", "OPTIONS").build();
    }

}