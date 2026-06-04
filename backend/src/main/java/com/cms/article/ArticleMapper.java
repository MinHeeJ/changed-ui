package com.cms.article;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    Article selectByCode(@Param("articleCode") String articleCode);

    List<Article> selectByFolderCode(@Param("folderCode") String folderCode, @Param("portalMode") boolean portalMode);

    List<Article> search(@Param("keyword") String keyword, @Param("portalMode") boolean portalMode);

    @Select("SELECT COUNT(*) FROM cms_article WHERE folder_code = #{folderCode} AND del_flag = FALSE")
    long countByFolderCode(@Param("folderCode") String folderCode);

    @Select("SELECT COALESCE(MAX(sort), 0) FROM cms_article WHERE folder_code = #{folderCode} AND del_flag = FALSE")
    Integer selectMaxSortByFolderCode(@Param("folderCode") String folderCode);
}
