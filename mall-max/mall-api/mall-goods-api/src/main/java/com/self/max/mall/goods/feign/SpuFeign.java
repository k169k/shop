package com.self.max.mall.goods.feign;

import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.Goods;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "mall-goods", path = "/spu",contextId = "spuFeign")
public interface SpuFeign {

    @GetMapping("/goods/{id}")
    RespResult<Goods> queryById(@PathVariable String id);
}
