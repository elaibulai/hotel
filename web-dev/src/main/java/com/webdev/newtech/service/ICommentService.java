package com.webdev.newtech.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.webdev.newtech.domain.Comment;

public interface ICommentService extends IService<Comment> {
    IPage<Comment> getPage(Integer pageNum, Integer pageSize, Comment comment);
}
