package com.self.max.mall.goods.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.goods.mapper.BrandMapper;
import com.self.max.mall.goods.mapper.CategoryMapper;
import com.self.max.mall.goods.mapper.SkuMapper;
import com.self.max.mall.goods.mapper.SpuMapper;
import com.self.max.mall.goods.model.*;
import com.self.max.mall.goods.service.SpuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class SpuServiceImpl extends ServiceImpl<SpuMapper, Spu> implements SpuService {

    @Autowired
    private SpuMapper spuMapper;
    @Autowired
    private SkuMapper skuMapper;
    @Autowired
    private CategoryMapper categoryMapper;
    @Autowired
    private BrandMapper brandMapper;
    /**
     * 产品保存
     * @param goods
     */
    @Override
    public void saveGoods(Goods goods) {
        //保存spu
        Spu spu = goods.getSpu();
        spu.setIsMarketable(1);
        spu.setIsDelete(0);
        spu.setStatus(1);
        spuMapper.insert(spu);
        //保存sku
        Date date=new Date();
        Category category = categoryMapper.selectById(spu.getCategoryTwoId());
        Brand brand = brandMapper.selectById(spu.getBrandId());
        for (Sku sku : goods.getSkus()) {
            //sku名字
            StringBuilder name = new StringBuilder(spu.getName());
            Map<String,String> skuAttrMap = JSON.parseObject(sku.getSkuAttribute(),Map.class);
            for (Map.Entry<String, String> entry : skuAttrMap.entrySet()) {
                name.append("  ").append(entry.getValue());
            }
            sku.setName(name.toString());
            //创建时间
            sku.setCreateTime(date);
            //修改时间
            sku.setUpdateTime(date);
            //分类Id
            sku.setCategoryId(spu.getCategoryTwoId());
            //分类名称
            sku.setCategoryName(category.getName());
            //品牌Id
            sku.setBrandId(spu.getBrandId());
            //品牌名称
            sku.setBrandName(brand.getName());
            //spuid
            sku.setSpuId(spu.getId());
            //状态
            sku.setStatus(1);

            //添加
            skuMapper.insert(sku);
        }
    }

    /**
     * 根据id查询商品
     * @param id
     * @return
     */
    @Override
    public Goods getGoodsById(String id) {
        Spu spu = spuMapper.selectById(id);
        QueryWrapper<Sku>  queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("spu_id",id);
        List<Sku> skus = skuMapper.selectList(queryWrapper);
        return new Goods(spu,skus);
    }
}
