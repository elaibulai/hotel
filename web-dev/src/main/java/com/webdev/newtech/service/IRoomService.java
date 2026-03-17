package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.Room;

public interface IRoomService extends IService<Room> {
    IPage<Room> getPage(Integer pageNum, Integer pageSize, Room room);
}
