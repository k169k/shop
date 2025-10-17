package com.self.max.mall.goods.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.goods.model.SkuAttribute;

import java.util.List;

public interface SkuAttributeService extends IService<SkuAttribute> {

    /**
     * 根据分类id查询分类集合
     */
    List<SkuAttribute> queryAttrByCategoryId(Integer categoryId);

    /**
     * 查询列表
     */
    List<SkuAttribute> querylist(SkuAttribute skuAttribute);

    /**
     * 分页查询
     */
    Page<SkuAttribute> queryListPage(SkuAttribute skuAttribute, Long page, Long size);
}
