package com.self.max.mall.goods.controller;

import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.Goods;
import com.self.max.mall.goods.service.SpuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spu")
public class SpuController {

    @Autowired
    private SpuService spuService;
    /**
     * 产品保存
     */
    @PostMapping("/save")
    public RespResult save(@RequestBody Goods goods){
        spuService.saveGoods( goods);
        return RespResult.success();
    }

    /**
     * 根据id查询商品
     */
    @GetMapping("/goods/{id}")
    public RespResult<Goods> queryById(@PathVariable String id){
        Goods goods = spuService.getGoodsById(id);
        return RespResult.success(goods);
    }
}
