package ru.itmo.wp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itmo.wp.domain.Post;
import ru.itmo.wp.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public List<Post> getAllPosts() {
        return postService.findAll();
    }

    @GetMapping("/post/{id}")
    public Post getPostById(@PathVariable String id) {
        long numId;
        try  {
            numId = Long.parseLong(id);
        } catch (Exception ignored) {
            numId = -1;
        }
        return postService.findById(numId);
    }

}
