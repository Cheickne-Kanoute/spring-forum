package com.ckan.spring_blog.service;

import com.ckan.spring_blog.entity.PostEntity;
import com.ckan.spring_blog.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {

    private final UserService userService;
    private final PostRepository postRepository;

    public PostEntity createPost(String title, String content, Long userId){
        String normalizedTitle = title == null ? "" : title.trim();
        String normalizedContent = content == null ? "" : content.trim();

        if (normalizedTitle.isBlank() || normalizedContent.isBlank()) {
            throw new IllegalArgumentException("Title and content cannot be blank");
        }

        var isTitleExists = postRepository.existsByTitleIgnoreCase(normalizedTitle);
        if(isTitleExists){
            throw new IllegalArgumentException("Title already exists");
        }

        var newPost = new PostEntity();
        newPost.setTitle(normalizedTitle);
        newPost.setContent(normalizedContent);
        newPost.setUser(userService.getUserById(userId));
        newPost.setPublishedAt(LocalDateTime.now());
        return postRepository.save(newPost);
    }

    public PostEntity updatePost(Long id, String title, String content){
        String normalizedTitle = title == null ? "" : title.trim();
        String normalizedContent = content == null ? "" : content.trim();

        if (normalizedTitle.isBlank() || normalizedContent.isBlank()) {
            throw new IllegalArgumentException("Title and content cannot be blank");
        }

        var existingPost = postRepository.findById(id).orElse(null);
        if(existingPost == null){
            throw new IllegalArgumentException("Post not found");
        }

        if (postRepository.existsByTitleIgnoreCaseAndIdNot(normalizedTitle, id)) {
            throw new IllegalArgumentException("Title already exists");
        }

        existingPost.setTitle(normalizedTitle);
        existingPost.setContent(normalizedContent);
        return postRepository.save(existingPost);
    }

    public Optional<PostEntity> findPostById(Long id){
        return postRepository.findById(id);
    }

    public void deletePost(Long id){
        postRepository.deleteById(id);
    }

    public List<PostEntity> getPosts(){
        return postRepository.findAllByOrderByPublishedAtDesc();
    }
}
