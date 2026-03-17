package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.SysUser;

import java.util.List;

public interface  ISysUserService extends IService<SysUser> {
    //分页查询
    IPage<SysUser> selectPage(Integer pageNum, Integer pageSize, SysUser user);
    //用户查询
    List<SysUser> getList(String loginName,String userName);
}

