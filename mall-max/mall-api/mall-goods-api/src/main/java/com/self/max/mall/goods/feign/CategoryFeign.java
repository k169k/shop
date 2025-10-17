package com.self.max.mall.goods.feign;

import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.Category;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "mall-goods", path = "/category",contextId = "categoryFeign")
public interface CategoryFeign {

    @GetMapping("/{id}")
    RespResult<Category> queryById(@PathVariable Integer id);
}
