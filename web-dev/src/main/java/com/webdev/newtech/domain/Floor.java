package com.webdev.newtech.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("floor")
public class Floor {
    @TableId(type = IdType.AUTO)
    Integer id;
    String floorName;
    String floorRemark;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public String getFloorRemark() {
        return floorRemark;
    }

    public void setFloorRemark(String floorRemark) {
        this.floorRemark = floorRemark;
    }
}
