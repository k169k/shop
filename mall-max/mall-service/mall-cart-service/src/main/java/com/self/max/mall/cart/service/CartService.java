package com.self.max.mall.cart.service;

import com.self.max.cart.model.Cart;

import java.util.List;

public interface CartService {

    /**
     * 添加商品到购物车
     */
    void addCart(String id,String userName,Integer num);

    /**
     * 购物车查询
     */
    List<Cart> queryCart(String userName);

    /**
     * 删除购物车
     */
    void deleteCart(List<String> id);

    /**
     * 根据id查询购物车
     */
    List<Cart> queryCartByIds(List<String> ids);
}
