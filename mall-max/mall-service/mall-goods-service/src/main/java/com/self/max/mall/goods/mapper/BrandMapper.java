package com.self.max.mall.goods.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.self.max.mall.goods.model.Brand;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface BrandMapper extends BaseMapper<Brand> {

    /**
     * 查询品牌集合id
     */
    @Select("select brand_id from category_brand where category_id=#{categoryId}")
    List<Integer> queryBrandIds(Integer categoryId);
}
