package ru.itmo.wp.web.page;

import ru.itmo.wp.model.domain.Article;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.service.ArticleService;
import ru.itmo.wp.web.exception.RedirectException;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

public class ArticlePage extends Page {
    private final ArticleService articleService = new ArticleService();
    private void create(HttpServletRequest request, Map<String, Object> view) throws ValidationException {
        if (getUser() == null) {
            setMessage("Unauthorized users can't create articles. Please, login.");
            throw new RedirectException("/enter");
        }
        Article article = new Article();
        article.setTitle(request.getParameter("title"));
        article.setText(request.getParameter("text"));
        article.setUserId(getUser().getId());
        articleService.validateCreation(article);
        articleService.create(article);
        setMessage("Article successfully created!");
        throw new RedirectException("/index");
    }

    private void action(HttpServletRequest request, Map<String, Object> view) {
        if (getUser() == null) {
            setMessage("Unauthorized users cannot create articles. Please, login.");
            throw new RedirectException("/enter");
        }
    }

}
