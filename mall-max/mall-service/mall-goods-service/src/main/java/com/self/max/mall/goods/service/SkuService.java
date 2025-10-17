package com.self.max.mall.goods.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.cart.model.Cart;
import com.self.max.mall.goods.model.Sku;

import java.util.List;

public interface SkuService extends IService<Sku> {

    /**
     * 减库存
     * @param carts
     */
    void dCount(List<Cart> carts);

    /**
     * 根据推广类型查询商品
     * @param type
     * @return
     */
    List<Sku> querySkuByTypeId(Integer type);

    /**
     * 根据分类删除指定推广数据
     */
    void deleteSkuItem(Integer type);

    /**
     * 修改
     */
    List<Sku> updateSkuByType(Integer type);
}
