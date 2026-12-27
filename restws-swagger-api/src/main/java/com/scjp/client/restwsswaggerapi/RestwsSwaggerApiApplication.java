package com.scjp.client.restwsswaggerapi;

import org.apache.cxf.transport.servlet.CXFServlet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:WEB-INF/cxf-servlet.xml")
public class RestwsSwaggerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestwsSwaggerApiApplication.class, args);
    }

    @Bean
    public ServletRegistrationBean<CXFServlet> cxfServletRegistration() {
        return new ServletRegistrationBean<>(new CXFServlet(), "/services/*");
    }

}
