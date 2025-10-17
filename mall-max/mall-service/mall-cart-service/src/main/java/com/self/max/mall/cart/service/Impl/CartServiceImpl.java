package com.self.max.mall.cart.service.Impl;

import com.self.max.util.RespResult;
import com.self.max.cart.model.Cart;
import com.self.max.mall.cart.mapper.CartMapper;
import com.self.max.mall.cart.service.CartService;
import com.self.max.mall.goods.feign.SkuFeign;
import com.self.max.mall.goods.model.Sku;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private SkuFeign skuFeign;
    @Autowired
    private MongoTemplate mongoTemplate;
    @Override
    public void addCart(String id, String userName, Integer num) {
        //id不能冲突
        String _id= id+userName;
        cartMapper.deleteById(_id);
        if(num>0){
            RespResult<Sku> skuRespResult = skuFeign.queryById(id);
            Sku sku = skuRespResult.getData();
            Cart cart = new Cart(_id,userName,sku.getName(),sku.getImage(),id,sku.getPrice(),num);
            cartMapper.save(cart);
        }
    }

    /**
     * 查询购物车
     * @param userName
     * @return
     */
    @Override
    public List<Cart> queryCart(String userName) {
        Cart cart = new Cart();
        cart.setUserName(userName);
        return cartMapper.findAll(Example.of(cart), Sort.by("_id"));
    }

    /**
     * 删除购物车
     * @param id
     */
    @Override
    public void deleteCart(List<String> id) {
        mongoTemplate.remove(Query.query(Criteria.where("_id").in(id)),Cart.class);
    }

    /**
     * 根据id查询购物车
     * @param ids
     * @return
     */
    @Override
    public List<Cart> queryCartByIds(List<String> ids) {
        Iterable<Cart> allById = cartMapper.findAllById(ids);
        return (List<Cart>) allById;
    }
}
