package com.webdev.newtech.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.webdev.newtech.domain.Comment;
import com.webdev.newtech.domain.Floor;
import com.webdev.newtech.mapper.CommentMapper;
import com.webdev.newtech.mapper.FloorMapper;
import com.webdev.newtech.service.ICommentService;
import com.webdev.newtech.service.IFloorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {
    @Autowired
    private CommentMapper resMapper;

    @Override
    public IPage<Comment> getPage(Integer pageNum, Integer pageSize, Comment user) {
        IPage<Comment> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();

        //写法1，根据条件like查询
        if( user.getCommentName() != null && !user.getCommentName().isEmpty()){
            queryWrapper.like("comment_name", user.getCommentName());
        }
        if( user.getCommentType() != null && !user.getCommentType().isEmpty()){
            queryWrapper.like("comment_type", user.getCommentType());
        }
        //写法二，根据条件like查询
        queryWrapper.like(user.getCommentName()!=null && !user.getCommentName().isEmpty(),"comment_name", user.getCommentName());
        queryWrapper.orderByDesc("id");
        IPage<Comment> pageInfo = resMapper.selectPage(page,queryWrapper);
        return pageInfo;
    }
}
