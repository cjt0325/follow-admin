package com.follow.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.follow.modules.system.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
    SysUser login(String username, String password);
}