package com.yashshree.payflow.service.impl;

import com.yashshree.payflow.entity.User;
import com.yashshree.payflow.repository.UserRepository;
import com.yashshree.payflow.service.UserService;
import com.yashshree.payflow.exception.ResourceNotFoundException;
import com.yashshree.payflow.exception.DuplicateResourceException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User saveUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists: " + user.getEmail()
            );
        }

        // Encrypt password before saving to database
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        )
                );
    }

    @Override
    public User updateUser(Long id, User user) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        )
                );

        // Check if the new email already belongs to another user
        if (!existingUser.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(user.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists: " + user.getEmail()
            );
        }

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());

        // Encrypt the new password before updating
        existingUser.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        existingUser.setRole(user.getRole());

        return userRepository.save(existingUser);
    }

    @Override
    public User getUserByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new ResourceNotFoundException(
                    "User not found with email: " + email
            );
        }

        return user;
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        )
                );

        userRepository.delete(user);
    }
}