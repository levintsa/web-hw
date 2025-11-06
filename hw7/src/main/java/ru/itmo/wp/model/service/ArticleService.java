package ru.itmo.wp.model.service;

import com.google.common.base.Strings;
import ru.itmo.wp.model.domain.Article;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.repository.ArticleRepository;
import ru.itmo.wp.model.repository.impl.ArticleRepositoryImpl;

import java.util.List;

public class ArticleService {
    private final ArticleRepository articleRepository = new ArticleRepositoryImpl();

    public void validateCreation(Article article) throws ValidationException {
        if (Strings.isNullOrEmpty(article.getTitle())) {
            throw new ValidationException("Article must contain title.");
        }

        String articleWs = article.getTitle().replaceAll("\\s","");
        if (articleWs.isEmpty()) {
            throw new ValidationException("Article must contain title.");
        }

        if (article.getTitle().length() > 255) {
            throw new ValidationException("Title must be at most 255 characters.");
        }

        if (Strings.isNullOrEmpty(article.getText())) {
            throw new ValidationException("Article must contain text");
        }

        String textWs = article.getText().replaceAll("\\s","");
        if (textWs.isEmpty()) {
            throw new ValidationException("Article must contain text.");
        }
    }
    public void create(Article article) {
        articleRepository.save(article);
    }
    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article find(long id) {
        return articleRepository.find(id);
    }

}
