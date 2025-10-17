package com.self.max.mall.goods.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.goods.model.Goods;
import com.self.max.mall.goods.model.Spu;

public interface SpuService extends IService<Spu> {

    /**
     * 传一个复合对象Goods
     */
    void saveGoods(Goods goods);

    /**
     * 查询商品id
     */
    Goods getGoodsById(String id);
}
