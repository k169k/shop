package com.self.max.mall.goods.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "brand")
public class Brand {

    @TableId(type = IdType.AUTO)
    private Integer id;// id,主键
    private String name;// 品牌名
    private String loge;// loge
    private Integer status;// 启用状态
    private String initial;// 首字母
    private Integer sort;// 排序

    @TableField(exist = false)
    private List<Category> categories;// 关联的分类
}
