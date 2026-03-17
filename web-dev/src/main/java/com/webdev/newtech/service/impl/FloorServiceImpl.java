package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.Floor;
import com.webdev.newtech.mapper.FloorMapper;
import com.webdev.newtech.service.IFloorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FloorServiceImpl extends ServiceImpl<FloorMapper, Floor> implements IFloorService {
    @Autowired
    private FloorMapper resMapper;

    @Override
    public IPage<Floor> getPage(Integer pageNum, Integer pageSize, Floor user) {
        IPage<Floor> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Floor> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getFloorName() != null && !user.getFloorName().isEmpty()){
            queryWrapper.like("floor_name", user.getFloorName());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getFloorName()!=null && !user.getFloorName().isEmpty(),"floor_name", user.getFloorName());
        queryWrapper.orderByDesc("id");
        IPage<Floor> pageInfo = resMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }
}
