package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.Res;
import com.webdev.newtech.domain.Type;

public interface IResService extends IService<Res> {
    IPage<Res> getPage(Integer pageNum, Integer pageSize, Res res);
}
