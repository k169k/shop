package com.self.max.mall.goods.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.self.max.mall.goods.model.SkuAttribute;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SkuAttributeMapper extends BaseMapper<SkuAttribute> {

    /**
     * 根据分类id查询属性集合
     */
    @Select("select * from sku_attribute where id in(select category_id from category_attr where category_id=#{categoryId})")
    List<SkuAttribute> queryByCategoryId(Integer categoryId);
}
