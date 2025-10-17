package com.self.max.mall.goods.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.goods.mapper.SkuAttributeMapper;
import com.self.max.mall.goods.model.SkuAttribute;
import com.self.max.mall.goods.service.SkuAttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkuAttributeServiceImpl extends ServiceImpl<SkuAttributeMapper, SkuAttribute> implements SkuAttributeService {

    @Autowired
    private SkuAttributeMapper skuAttributeMapper;

    /**
     * 根据分类id查询属性集合
     * @param categoryId
     * @return
     */
    @Override
    public List<SkuAttribute> queryAttrByCategoryId(Integer categoryId) {
        return skuAttributeMapper.queryByCategoryId(categoryId);
    }

    /**
     * 查询属性集合
     * @param skuAttribute
     * @return
     */
    @Override
    public List<SkuAttribute> querylist(SkuAttribute skuAttribute) {
        QueryWrapper<SkuAttribute> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(skuAttribute.getName()!=null, "name", skuAttribute.getName());
        return skuAttributeMapper.selectList(queryWrapper);
    }

    /**
     * 分页查询属性集合
     * @param skuAttribute
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<SkuAttribute> queryListPage(SkuAttribute skuAttribute, Long page, Long size) {
        QueryWrapper<SkuAttribute> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(skuAttribute.getName()!=null, "name", skuAttribute.getName());
        return skuAttributeMapper.selectPage(new Page<SkuAttribute>(page,size),queryWrapper);
    }
}
