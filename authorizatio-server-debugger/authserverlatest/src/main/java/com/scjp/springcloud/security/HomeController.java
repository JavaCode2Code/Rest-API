package com.scjp.springcloud.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
public class HomeController {

	@GetMapping("/")
	public ResponseEntity<Void> home() {

		return ResponseEntity.status(HttpStatus.FOUND)
				.location(URI.create("https://oidcdebugger.com/debug"))
				.build();


	}
}
