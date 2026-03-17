package com.webdev.newtech.controller;


import com.webdev.newtech.domain.Room;
import com.webdev.newtech.service.IRoomService;
import com.webdev.newtech.utils.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("room")
public class roomController {
    @Autowired
    IRoomService roomService;
    @GetMapping("add")
    public AjaxResult addRoom(Room room) {
        Boolean rs=roomService.save(room);
        if(rs){
            return AjaxResult.success("添加成功");
        }else{
            return AjaxResult.error("添加失败");
        }

    }

    @GetMapping("edit")
    public AjaxResult editRoom(Room room) {
        Boolean rs=roomService.updateById(room);
        if(rs){
            return AjaxResult.success("编辑成功");
        }else{
            return AjaxResult.error("编辑失败");
        }
    }

    @GetMapping("get")
    public AjaxResult getRoom(Integer id) {

        return AjaxResult.success(roomService.getById(id));
    }

    @GetMapping("list")
    public AjaxResult 获取房间列表分页形式(Integer pageNum, Integer pageSize,Room room) {
        return AjaxResult.success(roomService.getPage(pageNum, pageSize,room));
    }

    @PostMapping("remove/{roomId}")
    public AjaxResult deleteById(@PathVariable Integer roomId) {
        Boolean rs=roomService.removeById(roomId);
        if(rs){
            return AjaxResult.success("删除成功");
        }else{
            return AjaxResult.error("删除失败");
        }
    }
}
