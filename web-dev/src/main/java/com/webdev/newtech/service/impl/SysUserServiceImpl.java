package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.SysUser;
import com.webdev.newtech.mapper.SysUserMapper;
import com.webdev.newtech.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//必须要注册为服务类，@Service必须要有
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    //自动注入数据库操作实例
    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public IPage<SysUser> selectPage(Integer pageNum, Integer pageSize, SysUser user) {
        IPage<SysUser> page = new Page<>(pageNum, pageSize);
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getLoginName() != null && !user.getLoginName().isEmpty()){
            queryWrapper.like("login_name", user.getLoginName());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getUserName()!=null && !user.getUserName().isEmpty(),"user_name", user.getUserName());
        queryWrapper.orderByDesc("id");
        IPage<SysUser> pageInfo = sysUserMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }

    @Override
    public List<SysUser> getList(String loginName, String userName) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        if(loginName != null){
            queryWrapper.eq("login_name", loginName);
        }
        if(userName != null){
            queryWrapper.eq("user_name", userName);
        }
        return sysUserMapper.selectList(queryWrapper);
    }
}

