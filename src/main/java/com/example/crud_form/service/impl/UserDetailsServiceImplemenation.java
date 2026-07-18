package com.example.crud_form.service.impl;

import com.example.crud_form.dto.UserResponse;
import com.example.crud_form.entity.User;
import com.example.crud_form.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImplemenation implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Email not found with username: " + username));
        return new UserInfoDetails(user);
    }

    public User getCurrentUser() {
        return userRepository.findByEmail(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).orElseThrow(() -> new UsernameNotFoundException("UserName is not found"));
    }

    public UserResponse getCurrentUsername() {
        User user = getCurrentUser();
        UserResponse response = new UserResponse();
        response.setEmail(user.getEmail());
        response.setFirstname(user.getFirstName());
        response.setLastname(user.getLastName());
        response.setRole(user.getRole().name());
        return response;
    }
}
