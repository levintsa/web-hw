package ru.itmo.wp.web.page;


import com.google.common.base.Strings;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.service.UserService;
import ru.itmo.wp.web.exception.RedirectException;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@SuppressWarnings({"unused"})
public class Page {
    private final UserService userService = new UserService();
    private HttpServletRequest request;
    private void action(HttpServletRequest request, Map<String, Object> view) {
        // No operations.
    }

    protected void before(HttpServletRequest request, Map<String, Object> view) {
        this.request = request;
        putUser(view);
        putMessage(view);
        view.put("userCount", userService.findCount());
    }

    protected void after(HttpServletRequest request, Map<String, Object> view) {
    }

    protected User getUser() {
        return (User) request.getSession().getAttribute("user");
    }

    protected String getMessage() {
        return (String) request.getSession().getAttribute("message");
    }

    protected void setUser(User user) {
        request.getSession().setAttribute("user", user);
    }
    protected void setMessage(String message) {
        request.getSession().setAttribute("message", message);
    }
    protected void removeUser() {
        request.getSession().removeAttribute("user");
    }
    protected void putUser(Map<String, Object> view) {
        User user = getUser();
        if (user != null) {
            view.put("user", user);
        }
    }
    protected void putMessage(Map<String, Object> view) {
        String message = getMessage();
        if (!Strings.isNullOrEmpty(message)) {
            view.put("message", message);
            request.getSession().removeAttribute("message");
        }
    }

}

