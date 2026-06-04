package com.cms.auth;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cms.common.BaseEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("cms_user")
public class CmsUser extends BaseEntity {

    @TableId
    private Long id;
    private String username;
    private String password;
    private String role;
    private Boolean active;
}
