package com.ckan.spring_blog.controller;

import com.ckan.spring_blog.entity.PostEntity;
import com.ckan.spring_blog.entity.UserEntity;
import com.ckan.spring_blog.service.PostService;
import com.ckan.spring_blog.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class BlogController {

    private final UserService userService;
    private final PostService postService;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        model.addAttribute("posts", postService.getPosts());
        model.addAttribute("currentUser", session.getAttribute("user"));
        return "home";
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "login";
    }

    @GetMapping("/post/{id}")
    public String post(@PathVariable Long id, Model model) {

        PostEntity post = postService.findPostById(id).orElse(null);

        if (post == null) {
            return "redirect:/";
        }

        model.addAttribute("post", post);

        return "post";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        HttpSession session) {
        try {
            UserEntity user = userService.createOrGetUser(username);
            session.setAttribute("user", user);
            return "redirect:/";
        } catch (IllegalArgumentException ex) {
            return "redirect:/login?error=1";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }

    @GetMapping("/post/create")
    public String createPage(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        return "create-post";
    }

    @PostMapping("/post/create")
    public String createPost(@RequestParam String title,
                             @RequestParam String content,
                             HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        try {
            PostEntity newPost = postService.createPost(title, content, user.getId());
            return "redirect:/post/" + newPost.getId();
        } catch (IllegalArgumentException ex) {
            return "redirect:/post/create?error=1";
        }
    }

    @GetMapping("/post/edit/{id}")
    public String editPage(@PathVariable Long id,
                           HttpSession session,
                           Model model) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        PostEntity post = postService.findPostById(id).orElse(null);

        if (post == null) {
            return "redirect:/";
        }

        if (!user.getId().equals(post.getUser().getId())) {
            return "redirect:/";
        }

        model.addAttribute("post", post);

        return "edit-post";
    }

    @PostMapping("/post/update/{id}")
    public String updatePost(@PathVariable Long id,
                             @RequestParam String title,
                             @RequestParam String content,
                             HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        PostEntity post = postService.findPostById(id).orElse(null);

        if (post == null) {
            return "redirect:/";
        }

        if (!user.getId().equals(post.getUser().getId())) {
            return "redirect:/";
        }

        try {
            PostEntity updatedPost = postService.updatePost(id, title, content);
            return "redirect:/post/" + updatedPost.getId();
        } catch (IllegalArgumentException ex) {
            return "redirect:/post/edit/" + id + "?error=1";
        }
    }

    @PostMapping("/post/delete/{id}")
    public String deletePost(@PathVariable Long id,
                             HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        PostEntity post = postService.findPostById(id).orElse(null);

        if (post == null) {
            return "redirect:/";
        }

        if (!user.getId().equals(post.getUser().getId())) {
            return "redirect:/";
        }

        postService.deletePost(id);

        return "redirect:/";
    }
}
