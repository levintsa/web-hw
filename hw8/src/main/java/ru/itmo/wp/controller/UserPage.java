package ru.itmo.wp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ru.itmo.wp.service.UserService;

@Controller
public class UserPage extends Page {
    private final UserService userService;

    public UserPage(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/{id}")
    public String user(@PathVariable String id, Model model) {
        long numId;
        try  {
            numId = Long.parseLong(id);
        } catch (Exception ignored) {
            numId = -1;
        }
        model.addAttribute("user", userService.findById(numId));
        return "UserPage";
    }

    @GetMapping("/user/")
    public String userEmpty() {
        return "redirect:/";
    }

}
