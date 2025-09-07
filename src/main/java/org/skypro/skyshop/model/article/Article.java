package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private final String titleArticle;
    private final String contentArticle;
    private final UUID id;

    public Article(String titleAtricle, String contentArticle, UUID id) {
        this.titleArticle = titleAtricle;
        this.contentArticle = contentArticle;
        this.id = id;
    }

    @Override
    public UUID getID() {
        return id;
    }

    public String getTitleArticle() {
        return titleArticle;
    }

    public String getContentArticle() {
        return contentArticle;
    }

    @Override
    public String toString() {
        return titleArticle + "\n" + contentArticle;
    }

    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return titleArticle;
    }

    @JsonIgnore
    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String getStringRepresentation() {
        return "имя объекта " + titleArticle + ": " + contentArticle + ", тип объекта: " + getContentType();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(titleArticle, article.titleArticle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(titleArticle);
    }
}

