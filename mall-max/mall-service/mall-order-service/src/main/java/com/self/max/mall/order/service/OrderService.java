package com.self.max.mall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.order.model.Order;

public interface OrderService extends IService<Order> {
    /**
     * 添加订单
     * @param order
     * @return
     */
    Boolean addOrder(Order order);
}
