package ru.itmo.wp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import ru.itmo.wp.domain.Comment;
import ru.itmo.wp.domain.Post;
import ru.itmo.wp.form.validator.CommentValidator;
import ru.itmo.wp.security.Guest;
import ru.itmo.wp.service.PostService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Controller
public class PostPage extends Page {
    private final PostService postService;
    private final CommentValidator commentValidator;

    public PostPage(PostService postService, CommentValidator commentValidator) {
        this.postService = postService;
        this.commentValidator = commentValidator;
    }

    @InitBinder("addComment")
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(commentValidator);
    }

    @Guest
    @GetMapping("/post/{id}")
    public String post(@PathVariable String id, Model model) {
        long numId = checkNumber(id);
        Post post = postService.findById(numId);
        model.addAttribute("post", post);
        if (!model.containsAttribute("comment")) {
            model.addAttribute("comment", new Comment());
        }
        return "PostPage";
    }

    @Guest
    @GetMapping("/post/")
    public String postEmpty() {
        return "redirect:/";
    }

    @PostMapping("/post/{id}")
    public String addComment(@PathVariable(value = "id") String id,
                                @Valid @ModelAttribute("comment") Comment comment,
                                BindingResult bindingResult,
                                HttpSession httpSession)
    {
        if (bindingResult.hasErrors()) {
            return "redirect:/post/" + id;
        }
        long numId = checkNumber(id);
        Post post = postService.findById(numId);
        if (post != null) {
            postService.addComment(getUser(httpSession), post, comment);
        } else {
            putMessage(httpSession, "Invalid action!");
        }
        putMessage(httpSession, "Comment published!");
        return "redirect:/post/" + id;
    }

    private long checkNumber(String id) {
        long numId;
        try  {
            numId = Long.parseLong(id);
        } catch (Exception ignored) {
            numId = -1;
        }
        return numId;
    }
}
