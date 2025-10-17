package com.self.max.mall.goods.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.goods.mapper.CategoryMapper;
import com.self.max.mall.goods.model.Category;
import com.self.max.mall.goods.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper,Category> implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 根据父级id查询
     * @param parentId
     * @return
     */
    @Override
    public List<Category> findByParentId(Integer parentId) {
        QueryWrapper<Category> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("parent_id", parentId);
        return categoryMapper.selectList(queryWrapper);
    }

    /**
     * 查询所有
     * @return
     */
    @Override
    public List<Category> querylist(Category category) {
        QueryWrapper<Category> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(category.getName() != null, "name", category.getName());
        queryWrapper.eq(category.getLevel() != null, "level", category.getLevel());
        return categoryMapper.selectList(queryWrapper);
    }

    /**
     * 分页查询
     * @param category
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<Category> queryListPage(Category category, Long page, Long size) {
        QueryWrapper<Category> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(category.getName() != null, "name", category.getName());
        queryWrapper.eq(category.getLevel() != null, "level", category.getLevel());
        return categoryMapper.selectPage(new Page<>(page, size), queryWrapper);
    }
}
