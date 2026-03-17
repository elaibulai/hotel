package com.webdev.newtech.controller;

import com.webdev.newtech.domain.Res;
import com.webdev.newtech.domain.Type;
import com.webdev.newtech.service.IResService;
import com.webdev.newtech.service.ITypeService;
import com.webdev.newtech.utils.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("res")
public class resController {
    @Autowired
    IResService roomService;

    @GetMapping("add")
    public AjaxResult addRes(Res room) {
        Boolean rs=roomService.save(room);
        if(rs){
            return AjaxResult.success("添加成功");
        }else{
            return AjaxResult.error("添加失败");
        }

    }

    @GetMapping("edit")
    public AjaxResult editRes(Res room) {
        Boolean rs=roomService.updateById(room);
        if(rs){
            return AjaxResult.success("编辑成功");
        }else{
            return AjaxResult.error("编辑失败");
        }
    }

    @GetMapping("get")
    public AjaxResult getRes(Integer id) {

        return AjaxResult.success(roomService.getById(id));
    }

    @GetMapping("list")
    public AjaxResult 获取订单列表分页形式(Integer pageNum, Integer pageSize,Res room) {
        return AjaxResult.success(roomService.getPage(pageNum, pageSize,room));
    }

    @PostMapping("remove/{roomId}")
    public AjaxResult deleteResById(@PathVariable Integer roomId) {
        Boolean rs=roomService.removeById(roomId);
        if(rs){
            return AjaxResult.success("删除成功");
        }else{
            return AjaxResult.error("删除失败");
        }
    }
}
