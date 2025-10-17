package com.self.max.mall.canal.listener;

import com.alibaba.fastjson.JSON;
import com.self.max.mall.goods.model.Sku;
import com.self.max.mall.search.feign.SkuSearchFeign;
import com.self.max.mall.search.model.SkuEs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.javatool.canal.client.annotation.CanalTable;
import top.javatool.canal.client.handler.EntryHandler;

@Component
@CanalTable("sku")
public class SkuHandler implements EntryHandler<Sku> {

    @Autowired
    private SkuSearchFeign skuSearchFeign;

    /**
     * 修改
     * @param before
     * @param after
     */
    @Override
    public void update(Sku before, Sku after) {
        if (after.getStatus()==2){
            //删除
            skuSearchFeign.delete(after.getId());
        }else {
            SkuEs skuEs = JSON.parseObject(JSON.toJSONString(after), SkuEs.class);
            skuSearchFeign.add(skuEs);
        }
    }

    /**
     * 删除
     * @param sku
     */
    @Override
    public void delete(Sku sku) {
        skuSearchFeign.delete(sku.getId());
    }

    /**
     * 新增
     * @param sku
     */
    @Override
    public void insert(Sku sku) {
        if(sku.getStatus()==1){
            skuSearchFeign.add(JSON.parseObject(JSON.toJSONString(sku), SkuEs.class));
        }
    }
}
