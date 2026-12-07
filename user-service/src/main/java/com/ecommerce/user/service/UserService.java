package com.ecommerce.user.service;

import com.ecommerce.user.dto.UserResponseService;
import com.ecommerce.user.exceptions.UsernameAlreadyExistsException;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.user.dto.UserRequestService;
import com.ecommerce.user.model.User;
import com.ecommerce.user.repo.UserRepo;

@Service 
public class UserService implements UserDetailsService {

    private final UserRepo repo;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserService(UserRepo repo){
        this.repo = repo;
    }

    public UserResponseService register(UserRequestService request){
        if(repo.findByUsername(request.username()) != null){
            throw new UsernameAlreadyExistsException(
                "Username already exists"
            );
        }

        User user = new User();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        repo.save(user);
        return new UserResponseService(user.getUsername(), user.getPassword());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = repo.findByUsername(username);
        if(user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        return user;
    }
}