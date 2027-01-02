package io.github.raeperd.realworld.application.article;

import io.github.raeperd.realworld.application.article.ArticleModel.ArticleModelNested;
import io.github.raeperd.realworld.domain.article.Article;
import org.springframework.data.domain.Page;

import java.util.List;

record MultipleArticleModel(List<ArticleModelNested> articles, int articlesCount) {

    static MultipleArticleModel fromArticles(Page<Article> articles) {
        final var articlesCollected = articles.map(ArticleModelNested::fromArticle)
                .stream().toList();
        return new MultipleArticleModel(articlesCollected, (int) articles.getTotalElements());
    }
}
