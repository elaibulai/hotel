package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.Floor;

public interface IFloorService extends IService<Floor> {
    IPage<Floor> getPage(Integer pageNum, Integer pageSize, Floor floor);
}
