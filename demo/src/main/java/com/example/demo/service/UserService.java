package com.example.demo.service;

import com.example.demo.DTO.User.UserRequestDTO;
import com.example.demo.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User createUser(UserRequestDTO newUser){
        User user = new User();
        user.setUsername(newUser.getUsername());
        user.setEmail(newUser.getEmail());
        user.setPassword(passwordEncoder.encode(newUser.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public void deleteUserByUsername(long userId){
        userRepository.deleteById(userId);
    }

    public User getUserByUserId(long userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    public Page<User> getUsers(Pageable pageable) { return userRepository.findAll(pageable);}

    @Transactional
    public User putUserByUserId(long userId, UserRequestDTO updatedUser){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        user.setUsername(updatedUser.getUsername());
        user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        user.setEmail(updatedUser.getEmail());
        userRepository.save(user);
        return user;
    }

    @Transactional
    public User patchUserByUserId(long userId, Map<String, Object> updates){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        updates.forEach((key, value) -> {
            switch (key) {
                case "username":
                    if (value != null) user.setUsername((String) value);
                    break;
                case "password":
                    if (value != null) user.setPassword(passwordEncoder.encode((String) value));
                    break;
                case "email":
                    if (value != null) user.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        return userRepository.save(user);
    }

    public void deleteUserById(long userId) {
        userRepository.deleteById(userId);
    }

    public User getUserByUserUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("This user not found"));
    }
}
