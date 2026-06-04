package com.cms.article;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cms.common.BaseEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@TableName("cms_article")
public class Article extends BaseEntity {

    @TableId
    private Long id;
    private String articleCode;
    private String folderCode;
    private String title;
    private String contentMd;
    private String status;
    private LocalDateTime publishedAt;
    private Integer sort;
}
