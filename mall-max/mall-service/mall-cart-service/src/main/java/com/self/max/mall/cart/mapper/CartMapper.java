package com.self.max.mall.cart.mapper;

import com.self.max.cart.model.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CartMapper extends MongoRepository<Cart,String> {
}
