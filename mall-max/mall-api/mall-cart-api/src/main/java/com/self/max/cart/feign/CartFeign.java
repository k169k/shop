package com.self.max.cart.feign;

import com.self.max.util.RespResult;
import com.self.max.cart.model.Cart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(value = "mall-cart", path = "/cart")
public interface CartFeign {

    /**
     * 删除购物车
     */
    @DeleteMapping
     RespResult deleteCart(@RequestBody List<String> ids);

    /**
     * 根据ids查询购物车
     */
    @GetMapping
    RespResult<List<Cart>> queryCartByIds(@RequestParam List<String> ids);
}
