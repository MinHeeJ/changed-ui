package com.cms.folder;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cms.article.Article;
import com.cms.article.ArticleMapper;
import com.cms.common.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class FolderServiceImpl {

    private final FolderMapper folderMapper;
    private final ArticleMapper articleMapper;

    public FolderServiceImpl(FolderMapper folderMapper, ArticleMapper articleMapper) {
        this.folderMapper = folderMapper;
        this.articleMapper = articleMapper;
    }

    public List<Folder> getRootFolders() {
        return folderMapper.selectRootFolders();
    }

    public Map<String, Object> getChildren(String folderCode, boolean portalMode) {
        Folder folder = folderMapper.selectOne(new LambdaQueryWrapper<Folder>()
            .eq(Folder::getFolderCode, folderCode)
            .eq(Folder::getDelFlag, false)
            .last("LIMIT 1"));
        if (folder == null) {
            throw new BusinessException(404, "Folder not found");
        }

        List<Folder> folders = folderMapper.selectChildren(folderCode);
        List<Article> articles = articleMapper.selectByFolderCode(folderCode, portalMode);
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("folder", folder);
        response.put("folders", folders);
        response.put("articles", articles);
        return response;
    }

    public Folder create(Folder folder) {
        String parentFolderCode = folder.getParentFolderCode() == null || folder.getParentFolderCode().isBlank()
            ? "-1"
            : folder.getParentFolderCode();
        if (!"-1".equals(parentFolderCode) && folderMapper.countActiveFolderByCode(parentFolderCode) == 0) {
            throw new BusinessException("Active parent folder not found");
        }

        folder.setFolderCode(UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase());
        folder.setParentFolderCode(parentFolderCode);
        folder.setSort(folderMapper.selectMaxSortByParentFolderCode(parentFolderCode) + 1);
        if (folder.getActive() == null) {
            folder.setActive(true);
        }
        folderMapper.insert(folder);
        return folder;
    }

    public Folder update(String folderCode, Folder update) {
        Folder folder = getFolder(folderCode);
        folder.setTitle(update.getTitle());
        folder.setDescription(update.getDescription());
        if (update.getActive() != null) {
            folder.setActive(update.getActive());
        }
        folderMapper.updateById(folder);
        return folder;
    }

    public void delete(String folderCode) {
        Folder folder = getFolder(folderCode);
        if (folderMapper.countActiveChildren(folderCode) > 0) {
            throw new BusinessException("Cannot delete folder with active child folders");
        }
        if (articleMapper.countByFolderCode(folderCode) > 0) {
            throw new BusinessException("Cannot delete folder with articles");
        }
        folderMapper.deleteById(folder.getId());
    }

    private Folder getFolder(String folderCode) {
        Folder folder = folderMapper.selectOne(new LambdaQueryWrapper<Folder>()
            .eq(Folder::getFolderCode, folderCode)
            .eq(Folder::getDelFlag, false)
            .last("LIMIT 1"));
        if (folder == null) {
            throw new BusinessException(404, "Folder not found");
        }
        return folder;
    }
}
