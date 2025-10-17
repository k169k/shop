package com.self.max.mall.user.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("address")
public class Address implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;
    private String username;
    private String contact;
    private String address;
    private String phone;
    private Integer isDefault;
    private Integer provinceId;
    private Integer cityId;
    private Integer areaId;
}
