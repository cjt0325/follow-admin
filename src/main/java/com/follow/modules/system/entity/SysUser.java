package com.follow.modules.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.follow.base.entity.BaseEntity;
import lombok.Data;

@Data
@TableName("sys_user")
public class SysUser extends BaseEntity {
    
    private String username;
    private String password;
    
    @TableField("real_name")
    private String realName;
    
    private String phone;
    private String email;
    private String avatar;
    
    @TableField("org_id")
    private Long orgId;
    
    private Integer status;
}