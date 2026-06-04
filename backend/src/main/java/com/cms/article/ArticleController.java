package com.cms.article;

import com.cms.common.Result;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ArticleController {

    private final ArticleServiceImpl articleService;

    public ArticleController(ArticleServiceImpl articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/api/articles/{articleCode}")
    public Result<Article> getDetail(@PathVariable String articleCode) {
        return Result.ok(articleService.getDetail(articleCode));
    }

    @PostMapping("/api/articles")
    public Result<Article> create(@Valid @RequestBody ArticleCreateRequest request) {
        Article article = new Article();
        article.setFolderCode(request.folderCode());
        article.setTitle(request.title());
        article.setContentMd(request.contentMd());
        return Result.ok(articleService.create(article));
    }

    @PutMapping("/api/articles/{articleCode}")
    public Result<Article> update(@PathVariable String articleCode, @Valid @RequestBody ArticleUpdateRequest request) {
        Article article = new Article();
        article.setFolderCode(request.folderCode());
        article.setTitle(request.title());
        article.setContentMd(request.contentMd());
        return Result.ok(articleService.update(articleCode, article));
    }

    @DeleteMapping("/api/articles/{articleCode}")
    public Result<String> delete(@PathVariable String articleCode) {
        articleService.delete(articleCode);
        return Result.ok("Article deleted");
    }

    @PutMapping("/api/articles/{articleCode}/publish")
    public Result<Article> publish(@PathVariable String articleCode) {
        return Result.ok(articleService.publish(articleCode));
    }

    @PutMapping("/api/articles/{articleCode}/offline")
    public Result<Article> offline(@PathVariable String articleCode) {
        return Result.ok(articleService.offline(articleCode));
    }

    @GetMapping("/api/search")
    public Result<List<Article>> search(@RequestParam(defaultValue = "") String keyword,
                                        @RequestParam(defaultValue = "false") boolean portalMode) {
        return Result.ok(articleService.search(keyword, portalMode));
    }
}

record ArticleCreateRequest(
    @NotBlank(message = "folderCode is required") String folderCode,
    @NotBlank(message = "title is required") String title,
    @NotBlank(message = "contentMd is required") String contentMd
) {
}

record ArticleUpdateRequest(
    @NotBlank(message = "folderCode is required") String folderCode,
    @NotBlank(message = "title is required") String title,
    @NotBlank(message = "contentMd is required") String contentMd
) {
}
