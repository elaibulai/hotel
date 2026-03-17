package com.webdev.newtech.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("type")
public class Type {
    @TableId(type = IdType.AUTO)
    Integer id;
    String typeName;
    String typePrice;
    String typePeople;
    String typeNum;
    String typeAble;
    String typeRemark;
    String typeImg;

    public String getTypeImg() {
        return typeImg;
    }

    public void setTypeImg(String typeImg) {
        this.typeImg = typeImg;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getTypePrice() {
        return typePrice;
    }

    public void setTypePrice(String typePrice) {
        this.typePrice = typePrice;
    }

    public String getTypePeople() {
        return typePeople;
    }

    public void setTypePeople(String typePeople) {
        this.typePeople = typePeople;
    }

    public String getTypeNum() {
        return typeNum;
    }

    public void setTypeNum(String typeNum) {
        this.typeNum = typeNum;
    }

    public String getTypeAble() {
        return typeAble;
    }

    public void setTypeAble(String typeAble) {
        this.typeAble = typeAble;
    }

    public String getTypeRemark() {
        return typeRemark;
    }

    public void setTypeRemark(String typeRemark) {
        this.typeRemark = typeRemark;
    }
}
