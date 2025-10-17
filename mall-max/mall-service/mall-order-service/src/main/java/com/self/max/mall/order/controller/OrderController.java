package com.self.max.mall.order.controller;

import com.self.max.util.RespResult;
import com.self.max.mall.order.model.Order;
import com.self.max.mall.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 添加订单
     */
    @PostMapping
    public RespResult addOrder(@RequestBody Order order){
        Boolean result = orderService.addOrder(order);
        return result?RespResult.success():RespResult.error();
    }
}
