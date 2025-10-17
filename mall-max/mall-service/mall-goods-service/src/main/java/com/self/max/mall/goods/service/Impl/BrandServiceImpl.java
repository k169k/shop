package com.self.max.mall.goods.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.goods.mapper.BrandMapper;
import com.self.max.mall.goods.model.Brand;
import com.self.max.mall.goods.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl extends ServiceImpl<BrandMapper, Brand> implements BrandService {

    @Autowired
    private BrandMapper brandMapper;
    /**
     * 查询列表
     * @param brand
     * @return
     */
    @Override
    public List<Brand> queryList(Brand brand) {
        QueryWrapper<Brand> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(brand.getName()!=null&& !brand.getName().isEmpty(),"name", brand.getName());
        queryWrapper.eq(brand.getInitial()!=null&& !brand.getInitial().isEmpty(), "initial", brand.getInitial());
        return brandMapper.selectList(queryWrapper);
    }

    /**
     * 分页查询列表
     * @param brand
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<Brand> queryListPage(Brand brand, Long page, Long size) {
        QueryWrapper<Brand> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(brand.getName()!=null&& !brand.getName().isEmpty(),"name", brand.getName());

        return brandMapper.selectPage(new Page<Brand>(page,size),queryWrapper);
    }

    /**
     * 根据分类id查询品牌
     * @param categoryId
     * @return
     */
    @Override
    public List<Brand> queryByCategoryId(Integer categoryId) {
        //查询品牌ids
        List<Integer> brandIds = brandMapper.queryBrandIds(categoryId);
        //根据ids查询品牌集合
        if(brandIds!=null&&!brandIds.isEmpty()){
            QueryWrapper<Brand> queryWrapper = new QueryWrapper<>();
            queryWrapper.in("id",brandIds);
            return brandMapper.selectList(queryWrapper);
        }
        return null;
    }
}
