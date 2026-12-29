package com.scjp.springcloud.security.config;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.time.Duration;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.PasswordLookup;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

@Configuration
public class AuthorizationServerConfiguration {

	private static final String ROLES_CLAIM = "roles";

	@Value("${keyFile}")
	private String keyFile;

	@Value("${password}")
	private String password;

	@Value("${alias}")
	private String alias;

	@Value("${providerUrl}")
	private String providerUrl;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Bean
	@Order(Ordered.HIGHEST_PRECEDENCE)
	SecurityFilterChain authServerSecurityFilterChain(HttpSecurity http) {
		OAuth2AuthorizationServerConfigurer authorizationServerConfigurer =
				new OAuth2AuthorizationServerConfigurer();
		System.out.println("HIGHEST_PRECEDENCE");
		http.securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
				.with(authorizationServerConfigurer, Customizer.withDefaults())
				.authorizeHttpRequests(authorizeRequests -> authorizeRequests.anyRequest().authenticated());

		return http.build();
	}

	@Bean
	JwtDecoder jwtDecoder(JWKSource<SecurityContext> jwkSource) {
		System.out.println("HIGHEST_PRECEDENCE jwtDecoder");

		return OAuth2AuthorizationServerConfiguration.jwtDecoder(jwkSource);

	}

	@Bean
	JWKSource<SecurityContext> jwkSource()
			throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
		JWKSet jwkSet = buildJWKSet();
		System.out.println("HIGHEST_PRECEDENCE jwkSource");

		return (jwkSelector, securityContext) -> jwkSelector.select(jwkSet);

	}

	private JWKSet buildJWKSet() throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
		KeyStore keyStore = KeyStore.getInstance("pkcs12");
		try (InputStream fis = this.getClass().getClassLoader().getResourceAsStream(keyFile)) {
			keyStore.load(fis, alias.toCharArray());
			System.out.println("HIGHEST_PRECEDENCE buildJWKSet");
			return JWKSet.load(keyStore, name -> password.toCharArray());
		}

	}

	@Bean
	AuthorizationServerSettings providerSettings() {
		System.out.println("HIGHEST_PRECEDENCE providerSettings");

		return AuthorizationServerSettings.builder().issuer(providerUrl).build();

	}

	@Bean
	RegisteredClientRepository registeredClientRepository() {
		RegisteredClient registredClient = RegisteredClient.withId("couponservice").clientId("couponclientapp")
				.clientSecret(passwordEncoder.encode("9999"))
				.clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_POST)
				.authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
				.authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
				.redirectUri("https://oidcdebugger.com/debug").scope("read").scope("write")
				.tokenSettings(tokenSettings()).build();
		System.out.println("HIGHEST_PRECEDENCE registeredClientRepository");

		return new InMemoryRegisteredClientRepository(registredClient);

	}

	@Bean
	TokenSettings tokenSettings() {
		System.out.println("HIGHEST_PRECEDENCE tokenSettings");

		return TokenSettings.builder().accessTokenTimeToLive(Duration.ofMinutes(30L)).build();

	}
	@Order(2)
	@Bean
	OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer() {
		return context -> {
			if (context.getTokenType().equals(OAuth2TokenType.ACCESS_TOKEN)) {
				Authentication principal = context.getPrincipal();
				if (principal != null && principal.getAuthorities() != null) {
					Set<String> authorities = principal.getAuthorities()
							.stream().map(GrantedAuthority::getAuthority)
							.collect(Collectors.toSet());
					context.getClaims().claim(ROLES_CLAIM, authorities);
				}
			}
			System.out.println("HIGHEST_PRECEDENCE jwtCustomizer");

		};

	}

}
