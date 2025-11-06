package ru.itmo.wp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.itmo.wp.form.NoticeContent;
import ru.itmo.wp.form.UserCredentials;
import ru.itmo.wp.form.validator.NoticeContentValidator;
import ru.itmo.wp.service.NoticeService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Controller
public class NoticePage extends Page {
    private final NoticeService noticeService;

    private final NoticeContentValidator noticeContentValidator;

    public NoticePage(NoticeService noticeService, NoticeContentValidator noticeContentValidator) {
        this.noticeService = noticeService;
        this.noticeContentValidator = noticeContentValidator;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(noticeContentValidator);
    }

    @GetMapping("/notice")
    public String addNotice(Model model) {
        model.addAttribute("noticeForm", new NoticeContent());
        return "NoticePage";
    }

    @PostMapping("/notice")
    public String addNotice(@Valid @ModelAttribute("noticeForm") NoticeContent noticeContent,
                           BindingResult bindingResult,
                           HttpSession httpSession) {
        if (bindingResult.hasErrors()) {
            return "NoticePage";
        }

        noticeService.add(noticeContent);
        setMessage(httpSession, "Notice successfully added");

        return "redirect:";
    }
}
