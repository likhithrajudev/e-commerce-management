package com.ecommerce.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.user.model.User;

@Repository 
public interface UserRepo extends JpaRepository<User, Integer>{
    User findByUsername(String username);
}
