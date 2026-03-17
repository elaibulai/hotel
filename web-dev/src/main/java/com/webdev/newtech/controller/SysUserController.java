package com.webdev.newtech.controller;

import com.webdev.newtech.domain.SysUser;
import com.webdev.newtech.service.ISysUserService;
import com.webdev.newtech.utils.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("SysUser")
public class SysUserController {
    @Autowired
    private ISysUserService userService;

    /**
     * 新增用户
     * @param sysUser
     * @return
     */
    @GetMapping("save")
    public AjaxResult addUser(SysUser sysUser){
        try{
            userService.save(sysUser);
            return AjaxResult.success("新增成功");
        }catch (Exception e){
            System.out.println(e.getMessage());
            return AjaxResult.success("新增失败");
        }
    }

    /**
     * 根据ID查询用户
     * @param id
     * @return
     */
    @GetMapping("get")
    public AjaxResult getUserById(@RequestParam(required = true) Integer id){
        return AjaxResult.success(userService.getById(id));
    }

    /**
     * 更新指定主键id的用户
     * @param sysUser
     * @return
     */
    @GetMapping("update")
    public AjaxResult updateById(SysUser sysUser){
        if(sysUser==null||sysUser.getId()==null){
            return AjaxResult.error("更新用户必须传递主键id");
        }
        return AjaxResult.success(userService.updateById(sysUser));
    }

    /**
     * 删除指定主键id的用户
     * @param userId
     * @return
     */
    @PostMapping("remove/{userId}")
    public AjaxResult remove(@PathVariable("userId") Integer userId){
        return AjaxResult.success(userService.removeById(userId));
    }

    /**
     * 分页查询
     * @param sysUser
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("getList")
    public AjaxResult getList(SysUser sysUser,
                              @RequestParam(required = true) Integer pageNum,
                              @RequestParam(required = true) Integer pageSize){
        return AjaxResult.success(userService.selectPage(pageNum,pageSize,sysUser));
    }

}

