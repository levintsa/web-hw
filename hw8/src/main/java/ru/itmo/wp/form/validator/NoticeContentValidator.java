package ru.itmo.wp.form.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.itmo.wp.form.NoticeContent;
import ru.itmo.wp.form.UserCredentials;
import ru.itmo.wp.service.NoticeService;

@Component
public class NoticeContentValidator implements Validator {
    private final NoticeService noticeService;

    public NoticeContentValidator(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    public boolean supports(Class<?> clazz) {
        return NoticeContent.class.equals(clazz);
    }

    public void validate(Object target, Errors errors) {}
}
