package com.follow.modules.system.controller;

import com.follow.base.vo.Result;
import com.follow.common.utils.JwtUtil;
import com.follow.modules.system.entity.SysUser;
import com.follow.modules.system.service.SysUserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/system")
public class SysLoginController {

    @Resource
    private SysUserService sysUserService;

    @Resource
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "password", required = false) String password) {

        // 处理参数（可能是逗号分隔的字符串）
        if (username != null && username.contains(",")) {
            username = username.split(",")[0];
        }
        if (password != null && password.contains(",")) {
            password = password.split(",")[0];
        }

        if (username == null || username.trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }

        SysUser user = sysUserService.login(username.trim(), password.trim());
        String token = jwtUtil.createToken(user.getId(), user.getUsername());

        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("username", user.getUsername());
        userInfo.put("realName", user.getRealName());
        userInfo.put("email", user.getEmail());
        userInfo.put("phone", user.getPhone());
        map.put("user", userInfo);

        return Result.success(map);
    }
}