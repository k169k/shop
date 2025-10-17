package com.self.max.mall.canal.listener;

import com.self.max.mall.goods.feign.SkuFeign;
import com.self.max.mall.goods.model.AdItems;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.javatool.canal.client.annotation.CanalTable;
import top.javatool.canal.client.handler.EntryHandler;

@Component
@CanalTable("ad_items")
public class AdItemHandler implements EntryHandler<AdItems> {

    @Autowired
    private SkuFeign skuFeign;
    /**
     * 删除
     * @param adItems
     */
    @Override
    public void delete(AdItems adItems) {
        skuFeign.deleteSkuByTypeId(adItems.getType());
    }

    /**
     * 修改
     * @param before
     * @param after
     */
    @Override
    public void update(AdItems before, AdItems after) {
        if(!before.getType().equals(after.getType())){
            skuFeign.updateSkuByTypeId(before.getType());
        }
        skuFeign.updateSkuByTypeId(after.getType());
    }

    /**
     * 新增
     * @param adItems
     */
    @Override
    public void insert(AdItems adItems) {
        skuFeign.updateSkuByTypeId(adItems.getType());
    }
}
