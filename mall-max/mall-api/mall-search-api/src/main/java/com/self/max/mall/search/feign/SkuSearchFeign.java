package com.self.max.mall.search.feign;

import com.self.max.util.RespResult;
import com.self.max.mall.search.model.SkuEs;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "mall-search", path = "/search")
public interface SkuSearchFeign {

    /**
     * 增加
     */
    @PostMapping("/add")
    RespResult add(@RequestBody SkuEs skuEs);
    /**
     * 删除
     */
    @DeleteMapping("/del/{id}")
    RespResult delete(@PathVariable("id") String id);
}
