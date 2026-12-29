package com.scjp.springcloud.security.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.scjp.springcloud.security.entities.Coupon;
import com.scjp.springcloud.security.repos.CouponRepo;

@RestController
@RequestMapping("/couponapi")
public class CouponRestController {

    @Autowired
    CouponRepo repo;
    @GetMapping("/getAll/coupons")
    public Iterable<Coupon> getAllCoupons(Authentication authentication) {
        boolean isUser = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_USER".equals(authority.getAuthority())
                        || "USER".equals(authority.getAuthority()));
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isUser && !isAdmin) {
            throw new AccessDeniedException("Only users and admins can view coupons");
        }
        return repo.findAll();
    }

    @PostMapping("/coupons")
    public Coupon create(@RequestBody Coupon coupon, Authentication authentication) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isAdmin) {
            throw new AccessDeniedException("Only admins can create coupons");
        }
        if (repo.findByCode(coupon.getCode()) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Coupon already exists");
        }
        return repo.save(coupon);

    }
    @GetMapping("/coupons/{code}")
    public Coupon getCoupon(@PathVariable("code") String code, Authentication authentication) {
        boolean isUser = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_USER".equals(authority.getAuthority())
                        || "USER".equals(authority.getAuthority()));
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isUser && !isAdmin) {
            throw new AccessDeniedException("Only users and admins can view coupons");
        }
        return repo.findByCode(code);

    }

    @PutMapping("/coupons")
    public Coupon update(@RequestBody Coupon coupon, Authentication authentication) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isAdmin) {
            throw new AccessDeniedException("Only admins can update coupons");
        }
        return repo.save(coupon);
    }
    @PatchMapping("/coupons")
    public Coupon patch(@RequestBody Coupon coupon, Authentication authentication) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isAdmin) {
            throw new AccessDeniedException("Only admins can update coupons");
        }
        if (repo.findByCode(coupon.getCode()) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Coupon not found");
        }
        return repo.save(coupon);
    }

    @DeleteMapping("/coupons/{code}")
    public void delete(@PathVariable("code") String code, Authentication authentication) {
        boolean isAdmin = authentication != null && authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority())
                        || "ADMIN".equals(authority.getAuthority()));
        if (!isAdmin) {
            throw new AccessDeniedException("Only admins can delete coupons");
        }
        Coupon coupon = repo.findByCode(code);
        if (coupon != null) {
            repo.delete(coupon);
        }
    }

}
