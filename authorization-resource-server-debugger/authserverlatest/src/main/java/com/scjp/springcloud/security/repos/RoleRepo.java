package com.scjp.springcloud.security.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.scjp.springcloud.security.entities.Role;


public interface RoleRepo extends JpaRepository<Role, Long> {

}
