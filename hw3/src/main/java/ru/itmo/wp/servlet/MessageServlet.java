package ru.itmo.wp.servlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;

public class MessageServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String uri = request.getRequestURI();
        HttpSession session = request.getSession();
        switch (uri) {
            case ("/message/auth"):
                String user = request.getParameter("user");
                if (user != null) {
                    session.setAttribute("user", user);
                } else {
                    String recorded_user = (String) session.getAttribute("user");
                    if (recorded_user != null) {
                        user = recorded_user;
                    } else {
                        user = "";
                    }
                }
                writeJson(response, user);
                break;
            case ("/message/findAll"):
                writeJson(response, messages);
                break;
            case ("/message/add"):
                if (session.getAttribute("user") == null) {
                    break;
                }
                String text = request.getParameter("text");
                if (!text.isEmpty()) {
                    messages.add(new Message((String) session.getAttribute("user"), text));
                }
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
        response.setContentType("application/json");

    }
    private void writeJson(HttpServletResponse response, Object obj) throws IOException {
        String json = new Gson().toJson(obj);
        response.getWriter().print(json);
        response.getWriter().flush();
    }

    private static class Message {
        private final String user;
        private final String text;
        Message(String usr, String txt) {
            user = usr;
            text = txt;
        }
    }

    private final ArrayList<Message> messages = new ArrayList<>();
}

