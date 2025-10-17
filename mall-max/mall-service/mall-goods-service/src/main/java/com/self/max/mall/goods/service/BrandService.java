package com.self.max.mall.goods.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.goods.model.Brand;

import java.util.List;

public interface BrandService extends IService<Brand> {

    /**
     * 条件查询
     */
    List<Brand> queryList(Brand brand);

    /**
     * 条件分页查询
     */
    Page<Brand> queryListPage(Brand brand, Long page, Long size);

    /**
     * 根据分类id查询品牌集合
     */
    List<Brand> queryByCategoryId(Integer categoryId);
}
