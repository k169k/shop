package com.self.max.mall.goods.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.goods.model.Category;

import java.util.List;

public interface CategoryService extends IService<Category> {
    /**
     * 根据分类父id查询子类
     */
    List<Category> findByParentId(Integer parentId);

    /**
     * 查询所有分类
     */
    List<Category> querylist(Category category);

    /**
     * 分页查询
     */
    Page<Category> queryListPage(Category category, Long page, Long size);
}
