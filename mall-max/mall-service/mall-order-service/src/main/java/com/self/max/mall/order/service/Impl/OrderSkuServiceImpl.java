package com.self.max.mall.order.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.order.mapper.OrderSkuMapper;
import com.self.max.mall.order.model.OrderSku;
import com.self.max.mall.order.service.OrderSkuService;
import org.springframework.stereotype.Service;

@Service
public class OrderSkuServiceImpl extends ServiceImpl<OrderSkuMapper, OrderSku> implements OrderSkuService {
}
