package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.Room;
import com.webdev.newtech.mapper.RoomMapper;
import com.webdev.newtech.service.IRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper, Room> implements IRoomService {
    @Autowired
    private RoomMapper roomMapper;

    @Override
    public IPage<Room> getPage(Integer pageNum, Integer pageSize, Room user) {
        IPage<Room> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Room> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getRoomNum() != null && !user.getRoomNum().isEmpty()){
            queryWrapper.like("room_num", user.getRoomNum());
        }
        if( user.getRoomType() != null && !user.getRoomType().isEmpty()){
            queryWrapper.like("room_type", user.getRoomType());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getRoomNum()!=null && !user.getRoomNum().isEmpty(),"room_num", user.getRoomNum());
        queryWrapper.orderByDesc("id");
        IPage<Room> pageInfo = roomMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }
}
