package com.self.max.mall.goods.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "category")
public class Category {

    @TableId(type = IdType.AUTO)
    private Integer id;//主键id
    private String name;//分类名称
    private String level;//分类级别
    private Integer sort;//分类排序
    private Integer parentId;//父级id
    private Integer status;
}
