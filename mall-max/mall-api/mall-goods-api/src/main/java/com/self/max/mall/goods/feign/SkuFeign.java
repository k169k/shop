package com.self.max.mall.goods.feign;


import com.self.max.util.RespResult;
import com.self.max.cart.model.Cart;
import com.self.max.mall.goods.model.Sku;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "mall-goods", path = "/sku",contextId = "skuFeign")
public interface SkuFeign {

    /**
     * 根据商品类型查询商品
     * @param type 商品类型
     * @return 商品列表
     */
    @GetMapping("/adItems/type")
    List<Sku> querySkuByTypeId(Integer type);

    /**
     * 删除推广产品
     */
    @DeleteMapping("/adItems/type")
    RespResult deleteSkuByTypeId(@RequestParam("type") Integer type);

    /**
     * 更新推广产品
     */
    @PutMapping("/adItems/type")
    RespResult<List<Sku>> updateSkuByTypeId(@RequestParam("type") Integer type);

    /**
     * 根据id查询商品
     * @param id 商品id
     * @return 商品
     */
    @GetMapping("{id}")
    RespResult<Sku> queryById(@PathVariable("id") String id);

    /**
     * 扣减库存
     */
    @PutMapping("/dCount")
    RespResult dCount(@RequestBody List<Cart> carts);
}
