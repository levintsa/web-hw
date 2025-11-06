package ru.itmo.wp.form.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.itmo.wp.domain.Comment;
import ru.itmo.wp.form.UserCredentials;
import ru.itmo.wp.service.PostService;

@Component
public class CommentValidator implements Validator {
    private final PostService postService;

    public CommentValidator(PostService postService, PostService postService1) {

        this.postService = postService1;
    }

    public boolean supports(Class<?> clazz) {
        return Comment.class.equals(clazz);
    }

    public void validate(Object target, Errors errors) {
    }
}
