package com.cms.article;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AttachmentRefMapper {

    @Delete("DELETE FROM cms_attachment_ref WHERE ref_type = 'ARTICLE' AND ref_code = #{refCode}")
    void deleteByArticleCode(@Param("refCode") String refCode);
}
