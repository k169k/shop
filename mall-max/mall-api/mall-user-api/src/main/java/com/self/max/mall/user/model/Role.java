package com.self.max.mall.user.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "role")
public class Role {

    @TableId(type = IdType.AUTO)
    private Integer id;//id主键
    private String name;//姓名
    private String info;//信息
    private LocalDateTime createTime;//创建时间
    private Integer status;//状态
    private Integer userCount;//用户数量

    private List<Resource> Resources;
}
