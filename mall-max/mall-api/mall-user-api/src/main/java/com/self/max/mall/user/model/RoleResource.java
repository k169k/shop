package com.self.max.mall.user.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "role_resource")
public class RoleResource {

    @TableId(type = IdType.AUTO)
    private Integer id;//主键Id
    private Integer roleId;//角色Id
    private Integer resourceId;//资源Id
}
