package com.self.max.mall.cart.controller;

import com.self.max.util.RespResult;
import com.self.max.cart.model.Cart;
import com.self.max.mall.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    /**
     * 添加购物车
     * @param id
     *
     * @param num
     */
    @GetMapping("/{id}/{num}")
    public RespResult addCart(@PathVariable String id, @PathVariable Integer num) {
        String userName="lzm";
        cartService.addCart(id,userName,num);
        return RespResult.success();
    }

    /**
     * 查询购物车
     */
    @GetMapping("list")
    public RespResult<List<Cart>> queryCart() {
        String userName="lzm";
        return RespResult.success(cartService.queryCart(userName));
    }

    /**
     * 删除购物车
     */
    @DeleteMapping
    public RespResult deleteCart(@RequestBody List<String> ids) {
        cartService.deleteCart(ids);
        return RespResult.success();
    }

    /**
     * 根据ids查询购物车
     */
    @GetMapping
    public RespResult<List<Cart>> queryCartByIds(@RequestParam List<String> ids) {
        return RespResult.success(cartService.queryCartByIds(ids));
    }
}
