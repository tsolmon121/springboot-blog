
package me.tuya.controller;

import lombok.RequiredArgsConstructor;
import me.tuya.domain.Article;
import me.tuya.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {

    private final BlogService blogService;

    // Display all articles
    @GetMapping("/articles")
    public String getArticles(Model model) {
        List<Article> articles = blogService.getAll();
        model.addAttribute("articles", articles);

        return "articles";
    }

    // Display one article
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        Article article = blogService.getById(id);
        model.addAttribute("article", article);

        return "article";
    }

    // Open create or edit page
    @GetMapping("/new-article")
    public String newArticle(
            @RequestParam(required = false) Long id,
            Model model) {

        if (id == null) {
            model.addAttribute("article", new Article());
        } else {
            Article article = blogService.getById(id);
            model.addAttribute("article", article);
        }

        return "newArticle";
    }
}
