package com.ckan.spring_blog.service;

import com.ckan.spring_blog.entity.PostEntity;
import com.ckan.spring_blog.entity.UserEntity;
import com.ckan.spring_blog.repository.PostRepository;
import com.ckan.spring_blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserEntity createOrGetUser(String username) {
        String normalizedUsername = username == null ? "" : username.trim();

        if (normalizedUsername.isBlank()) {
            throw new IllegalArgumentException("Username cannot be blank");
        }

        return userRepository.findByUsernameIgnoreCase(normalizedUsername)
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setUsername(normalizedUsername);
                    return userRepository.save(newUser);
                });
    }

    public UserEntity findByUsername(String username){

        return userRepository.findByUsernameIgnoreCase(username).orElse(null);

    }

    public boolean existsByUsername(String username){
        return userRepository.existsByUsernameIgnoreCase(username);
    }

    public List<PostEntity> getUsersPosts(Long userId){
        return postRepository.findByUserId(userId);
    }

    public UserEntity getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }

}
