package com.self.max.mall.order.service.Impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.util.RespResult;
import com.self.max.cart.feign.CartFeign;
import com.self.max.cart.model.Cart;
import com.self.max.mall.goods.feign.SkuFeign;
import com.self.max.mall.order.mapper.OrderMapper;
import com.self.max.mall.order.mapper.OrderSkuMapper;
import com.self.max.mall.order.model.Order;
import com.self.max.mall.order.model.OrderSku;
import com.self.max.mall.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderSkuMapper orderSkuMapper;
    @Autowired
    private CartFeign cartFeign;
    @Autowired
    private SkuFeign skuFeign;
    /**
     * 添加订单
     * @param order
     * @return
     */
    @GlobalTransactional
    @Override
    public Boolean addOrder(Order order) {
        //数据完善
        order.setId(IdWorker.getIdStr());
        order.setCreateTime(new Date());
        order.setUpdateTime(new Date());
        //查购物车
        RespResult<List<Cart>> listRespResult = cartFeign.queryCartByIds(order.getCartIds());
        List<Cart> carts = listRespResult.getData();
        if(carts==null||carts.isEmpty()){
            return false;
        }
        //减库存
        skuFeign.dCount(carts);
        //添加明细
        int total=0;
        int money=0;
        for (Cart cart : carts) {
            OrderSku orderSku = JSON.parseObject(JSON.toJSONString(cart), OrderSku.class);
            orderSku.setId(IdWorker.getIdStr());
            orderSku.setOrderId(order.getId());
            orderSku.setMoney(orderSku.getPrice()*orderSku.getNum());
            money+=orderSku.getMoney();
            total+=orderSku.getNum();
            //添加
            orderSkuMapper.insert(orderSku);
        }
        //添加订单
        order.setTotalNum(total);
        order.setMoney(money);
        orderMapper.insert(order);
        //删除购物车
        cartFeign.deleteCart(order.getCartIds());
        return true;
    }
}
