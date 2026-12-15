package com.scjp.jersey.config;

import com.scjp.jersey.ws.ProductResource;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import static org.springframework.boot.autoconfigure.AutoConfigurationPackages.register;

@Component
public class JerseyConfig extends ResourceConfig {

	public JerseyConfig() {
		register(ProductResource.class);
	}

}
