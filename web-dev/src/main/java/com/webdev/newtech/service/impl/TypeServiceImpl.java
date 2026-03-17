package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.Room;
import com.webdev.newtech.domain.Type;
import com.webdev.newtech.mapper.RoomMapper;
import com.webdev.newtech.mapper.TypeMapper;
import com.webdev.newtech.service.IRoomService;
import com.webdev.newtech.service.ITypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TypeServiceImpl extends ServiceImpl<TypeMapper, Type> implements ITypeService {
    @Autowired
    private TypeMapper typeMapper;

    @Override
    public IPage<Type> getPage(Integer pageNum, Integer pageSize, Type user) {
        IPage<Type> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Type> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getTypeName() != null && !user.getTypeName().isEmpty()){
            queryWrapper.like("type_name", user.getTypeName());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getTypeName()!=null && !user.getTypeName().isEmpty(),"type_name", user.getTypeName());
        queryWrapper.orderByDesc("id");
        IPage<Type> pageInfo = typeMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }
}
