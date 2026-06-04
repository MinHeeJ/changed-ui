package com.cms.article;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cms.common.BusinessException;
import com.cms.folder.Folder;
import com.cms.folder.FolderMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ArticleServiceImpl {

    private final ArticleMapper articleMapper;
    private final FolderMapper folderMapper;
    private final AttachmentRefMapper attachmentRefMapper;

    public ArticleServiceImpl(ArticleMapper articleMapper, FolderMapper folderMapper, AttachmentRefMapper attachmentRefMapper) {
        this.articleMapper = articleMapper;
        this.folderMapper = folderMapper;
        this.attachmentRefMapper = attachmentRefMapper;
    }

    public Article getDetail(String articleCode) {
        Article article = articleMapper.selectByCode(articleCode);
        if (article == null) {
            throw new BusinessException(404, "Article not found");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        boolean authenticated = authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getName());
        if (!authenticated && !"PUBLISHED".equals(article.getStatus())) {
            throw new BusinessException(404, "Article not found");
        }
        return article;
    }

    public Article create(Article article) {
        validateActiveFolder(article.getFolderCode());
        article.setArticleCode(UUID.randomUUID().toString().replace("-", "").toUpperCase());
        article.setStatus("DRAFT");
        article.setPublishedAt(null);
        article.setSort(articleMapper.selectMaxSortByFolderCode(article.getFolderCode()) + 1);
        articleMapper.insert(article);
        return article;
    }

    public Article update(String articleCode, Article update) {
        Article article = requireArticle(articleCode);
        validateActiveFolder(update.getFolderCode());
        article.setFolderCode(update.getFolderCode());
        article.setTitle(update.getTitle());
        article.setContentMd(update.getContentMd());
        if ("PUBLISHED".equals(article.getStatus())) {
            article.setStatus("DRAFT");
            article.setPublishedAt(null);
        }
        articleMapper.updateById(article);
        return article;
    }

    public Article publish(String articleCode) {
        Article article = requireArticle(articleCode);
        if ("PUBLISHED".equals(article.getStatus())) {
            throw new BusinessException("Article is already published");
        }
        if (!"DRAFT".equals(article.getStatus())) {
            throw new BusinessException("Only draft articles can be published");
        }
        article.setStatus("PUBLISHED");
        article.setPublishedAt(LocalDateTime.now());
        articleMapper.updateById(article);
        return article;
    }

    public Article offline(String articleCode) {
        Article article = requireArticle(articleCode);
        if (!"PUBLISHED".equals(article.getStatus())) {
            throw new BusinessException("Only published articles can be set offline");
        }
        article.setStatus("OFFLINE");
        articleMapper.updateById(article);
        return article;
    }

    public void delete(String articleCode) {
        Article article = requireArticle(articleCode);
        attachmentRefMapper.deleteByArticleCode(articleCode);
        articleMapper.deleteById(article.getId());
    }

    public List<Article> search(String keyword, boolean portalMode) {
        String normalized = keyword == null ? "" : keyword.trim();
        if (!normalized.isEmpty() && normalized.length() < 2) {
            return Collections.emptyList();
        }
        return articleMapper.search(normalized, portalMode);
    }

    private Article requireArticle(String articleCode) {
        Article article = articleMapper.selectByCode(articleCode);
        if (article == null) {
            throw new BusinessException(404, "Article not found");
        }
        return article;
    }

    private void validateActiveFolder(String folderCode) {
        Folder folder = folderMapper.selectOne(new LambdaQueryWrapper<Folder>()
            .eq(Folder::getFolderCode, folderCode)
            .eq(Folder::getActive, true)
            .eq(Folder::getDelFlag, false)
            .last("LIMIT 1"));
        if (folder == null) {
            throw new BusinessException("Active folder not found");
        }
    }
}
