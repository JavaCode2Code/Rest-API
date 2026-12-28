/*
package com.bharath.springcloud.security;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.core.userdetails.UserDetails;

import com.bharath.springcloud.security.entities.User;
import com.bharath.springcloud.security.repos.UserRepo;

class UserDetailsServiceImplTest {

	private final UserRepo userRepo = org.mockito.Mockito.mock(UserRepo.class);
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	private final UserDetailsServiceImpl userDetailsService = new UserDetailsServiceImpl(userRepo, passwordEncoder);

	@Test
	void migratesPlainTextPasswordToBcryptWhenLoadingUser() {
		User user = userWithPassword("legacy-password");
		when(userRepo.findByEmail(user.getEmail())).thenReturn(user);
		when(userRepo.save(user)).thenReturn(user);

		UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());

		assertTrue(passwordEncoder.matches("legacy-password", userDetails.getPassword()));
		verify(userRepo).save(user);
	}

	@Test
	void leavesExistingBcryptPasswordUnchanged() {
		User user = userWithPassword(passwordEncoder.encode("already-hashed"));
		when(userRepo.findByEmail(user.getEmail())).thenReturn(user);

		UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());

		assertTrue(passwordEncoder.matches("already-hashed", userDetails.getPassword()));
		verify(userRepo, never()).save(user);
	}

	private User userWithPassword(String password) {
		User user = new User();
		user.setEmail("doug@bailey.com");
		user.setPassword(password);
		user.setRoles(Set.of());
		return user;
	}
}
*/
