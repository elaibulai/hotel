package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.Room;
import com.webdev.newtech.domain.Type;

public interface ITypeService extends IService<Type> {
    IPage<Type> getPage(Integer pageNum, Integer pageSize, Type type);
}
