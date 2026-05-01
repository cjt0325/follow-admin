package com.follow.modules.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.follow.common.exception.BusinessException;
import com.follow.common.utils.BCryptUtil;
import com.follow.modules.system.entity.SysUser;
import com.follow.modules.system.mapper.SysUserMapper;
import com.follow.modules.system.service.SysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public SysUser login(String username, String password) {
        log.info("开始查询用户：username={}", username);
        
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        
        SysUser user = getOne(wrapper);
        
        if (user == null) {
            log.error("未找到用户：username={}", username);
            throw new BusinessException("用户不存在");
        }
        
        log.info("找到用户：id={}, username={}", user.getId(), user.getUsername());
        log.info("输入的密码：{}", password);
        log.info("数据库密码：{}", user.getPassword());
        
        boolean matches = BCryptUtil.matches(password, user.getPassword());
        log.info("密码验证结果：{}", matches);

        if (!matches) {
            throw new BusinessException("密码错误");
        }

        if (user.getStatus() == 0) {
            throw new BusinessException("账号已禁用");
        }

        return user;
    }
}