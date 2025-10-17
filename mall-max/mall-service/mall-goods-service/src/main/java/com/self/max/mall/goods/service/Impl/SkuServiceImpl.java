package com.self.max.mall.goods.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.cart.model.Cart;
import com.self.max.mall.goods.mapper.AdItemsMapper;
import com.self.max.mall.goods.mapper.SkuMapper;
import com.self.max.mall.goods.model.AdItems;
import com.self.max.mall.goods.model.Sku;
import com.self.max.mall.goods.service.SkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@CacheConfig(cacheNames = "ad-items-skus")
@Service
public class SkuServiceImpl extends ServiceImpl<SkuMapper, Sku> implements SkuService {

    @Autowired
    private SkuMapper skuMapper;
    @Autowired
    private AdItemsMapper adItemsMapper;

    /**
     * 扣减库存
     * @param carts
     */
    @Transactional
    @Override
    public void dCount(List<Cart> carts) {
        for (Cart cart : carts) {
            int i = skuMapper.dCount(cart.getSkuId(), cart.getNum());
            if(i<=0){
                throw new RuntimeException("库存不足");
            }
        }
    }

    /**
     * 根据推广类型查询商品
     * @param type
     * @return
     */
    @Override
    @Cacheable(key = "#type")
    public List<Sku> querySkuByTypeId(Integer type) {
        QueryWrapper<AdItems> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", type);
        List<AdItems> adItems = adItemsMapper.selectList(queryWrapper);

        List<String> skuIds = adItems.stream().map(AdItems::getSkuId).collect(Collectors.toList());
        return skuMapper.selectBatchIds(skuIds);
    }

    /**
     * 删除推广商品
     * @param type
     */
    @CacheEvict(key = "#type")
    @Override
    public void deleteSkuItem(Integer type) {

    }

    /**
     * 更新推广商品
     * @param type
     * @return
     */
    @CachePut(key = "#type")
    @Override
    public List<Sku> updateSkuByType(Integer type) {
        QueryWrapper<AdItems> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", type);
        List<AdItems> adItems = adItemsMapper.selectList(queryWrapper);

        List<String> skuIds = adItems.stream().map(AdItems::getSkuId).collect(Collectors.toList());
        return skuMapper.selectBatchIds(skuIds);
    }


}
