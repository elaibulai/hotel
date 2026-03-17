package com.webdev.newtech.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("res")
public class Res {
    @TableId(type = IdType.AUTO)
    Integer id;
    String resName;
    String resNum;
    String resIdcard;
    String resTel;
    String resPretime;
    String resQuittime;
    String resSta;
    Float resPay;

    public Float getResPay() {
        return resPay;
    }

    public void setResPay(Float resPay) {
        this.resPay = resPay;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getResName() {
        return resName;
    }

    public void setResName(String resName) {
        this.resName = resName;
    }

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public String getResIdcard() {
        return resIdcard;
    }

    public void setResIdcard(String resIdcard) {
        this.resIdcard = resIdcard;
    }

    public String getResTel() {
        return resTel;
    }

    public void setResTel(String resTel) {
        this.resTel = resTel;
    }

    public String getResPretime() {
        return resPretime;
    }

    public void setResPretime(String resPretime) {
        this.resPretime = resPretime;
    }

    public String getResQuittime() {
        return resQuittime;
    }

    public void setResQuittime(String resQuittime) {
        this.resQuittime = resQuittime;
    }

    public String getResSta() {
        return resSta;
    }

    public void setResSta(String resSta) {
        this.resSta = resSta;
    }
}
