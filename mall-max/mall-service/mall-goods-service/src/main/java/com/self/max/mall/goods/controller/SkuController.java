package com.self.max.mall.goods.controller;

import com.self.max.util.RespResult;
import com.self.max.cart.model.Cart;
import com.self.max.mall.goods.model.Sku;
import com.self.max.mall.goods.service.SkuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sku")
public class SkuController {

    @Autowired
    private SkuService skuService;
    /**
     * 根据推广产品分类查询推广产品
     */
    @GetMapping("/adItems/type")
     public List<Sku> querySkuByTypeId(Integer type){
        return skuService.querySkuByTypeId(type);
     }

     /**
      * 删除推广产品
      */
     @DeleteMapping("/adItems/type")
     public RespResult deleteSkuByTypeId(@RequestParam("type") Integer type){
         skuService.deleteSkuItem(type);
         return RespResult.success();
     }

     /**
      * 更新推广产品
      */
    @PutMapping("/adItems/type")
    public RespResult<List<Sku>> updateSkuByTypeId(@RequestParam("type") Integer type){
       skuService.updateSkuByType(type);
        return RespResult.success();
    }

    /**
      * 根据id查询推广产品
      */
    @GetMapping("{id}")
    public RespResult<Sku> queryById(@PathVariable("id") String id){
        Sku byId = skuService.getById(id);
        return RespResult.success(byId);
    }

    /**
     * 库存递减
     */
    @PutMapping("/dCount")
    public RespResult dCount(@RequestBody List<Cart> carts){
        skuService.dCount(carts);
        return RespResult.success();
    }
}
