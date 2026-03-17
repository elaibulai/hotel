package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.Res;
import com.webdev.newtech.domain.Type;
import com.webdev.newtech.mapper.ResMapper;
import com.webdev.newtech.mapper.TypeMapper;
import com.webdev.newtech.service.IResService;
import com.webdev.newtech.service.ITypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResServiceImpl extends ServiceImpl<ResMapper, Res> implements IResService {
    @Autowired
    private ResMapper resMapper;

    @Override
    public IPage<Res> getPage(Integer pageNum, Integer pageSize, Res user) {
        IPage<Res> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Res> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getResName() != null && !user.getResName().isEmpty()){
            queryWrapper.like("res_name", user.getResName());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getResName()!=null && !user.getResName().isEmpty(),"res_name", user.getResName());
        queryWrapper.orderByDesc("id");
        IPage<Res> pageInfo = resMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }
}
