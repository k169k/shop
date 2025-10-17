package com.self.max.mall.user.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "resource")
public class Resource {

    @TableId(type = IdType.AUTO)
    private Integer id;// 资源id
    private String name;// 资源名称
    private String info;// 资源描述
    private LocalDateTime createTime;// 创建时间
    private String kind;// 资源类型
}
