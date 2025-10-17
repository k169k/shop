package com.self.max.mall.search.controller;

import com.self.max.util.RespResult;
import com.self.max.mall.search.model.SkuEs;
import com.self.max.mall.search.service.SkuSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/search")
public class SkuSearchController {

    @Autowired
    private SkuSearchService skuSearchService;
    /**
     * 增加
     */
    @PostMapping("/add")
    public RespResult add(@RequestBody SkuEs skuEs){
        skuSearchService.add(skuEs);
        return RespResult.success();
    }
    /**
     * 删除
     */
    @DeleteMapping("/del/{id}")
    public RespResult delete(@PathVariable("id") String id){
        skuSearchService.delete(id);
        return RespResult.success();
    }
    /**
     * 搜索
     */
    @GetMapping
    public RespResult<Map<String,Object>> search(@RequestParam(required = false) Map<String,Object> params) throws IOException {
        Map<String, Object> search = skuSearchService.search(params);
        search.put("params", params);
        return RespResult.success(search);
    }
}
