package com.webdev.newtech.controller;

import ch.qos.logback.core.util.MD5Util;
import com.webdev.newtech.config.JwtConfig;
import com.webdev.newtech.domain.SysUser;
import com.webdev.newtech.service.ISysUserService;
import com.webdev.newtech.utils.AjaxResult;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class authController {
    @Autowired
    ISysUserService userService;

    @Resource
    JwtConfig jwtConfig;
    @GetMapping("authInfo")
    public AjaxResult getUserInfo() {
        return AjaxResult.success("添加成功");
    }

    @PostMapping("login")
    public AjaxResult login(@RequestParam(required = true) String loginName,@RequestParam(required = true) String password) {
        List<SysUser> list=userService.getList(loginName,null);
        if(list.size()==0){
           return AjaxResult.error("登录名不存在");
        }else{
            SysUser user=list.get(0);
            if(user.getPassword().equals(password)){
                String token=jwtConfig.createToken(loginName);
                Map<String ,Object> reMap=new HashMap<>();
                reMap.put("token",token);
                reMap.put("user",user);
                return AjaxResult.success(reMap);
            }else{
                return AjaxResult.error("密码错误");
            }
        }
    }

    @PostMapping("logout")
    public AjaxResult logout() {
        return AjaxResult.success("添加成功");
    }
}
