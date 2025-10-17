package com.self.max.mall.goods.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.SkuAttribute;
import com.self.max.mall.goods.service.SkuAttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/skuAttribute")
public class SkuAttributeController {

    @Autowired
    private SkuAttributeService skuAttributeService;

    /**
     * 查询所有属性
     */
    @PostMapping("/search")
    public RespResult<List<SkuAttribute>> queryList(SkuAttribute skuAttribute){
        List<SkuAttribute> skuAttributes = skuAttributeService.querylist(skuAttribute);
        return RespResult.success(skuAttributes);
    }

    /**
     * 分页查询属性
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<List<SkuAttribute>> queryList(
            @RequestBody SkuAttribute skuAttribute,
            @PathVariable Long page,
            @PathVariable Long size
    ){
        Page<SkuAttribute> skuAttributes = skuAttributeService.queryListPage(skuAttribute, page, size);
        return RespResult.success(skuAttributes);
    }

    /**
     * 根据id查询属性
     */
    @GetMapping("/{id}")
    public RespResult<SkuAttribute> queryById(@PathVariable Integer id){
        SkuAttribute skuAttribute = skuAttributeService.getById(id);
        return RespResult.success(skuAttribute);
    }

    /**
     * 新增属性
     */
    @PostMapping
    public RespResult add(@RequestBody SkuAttribute skuAttribute){
       skuAttributeService.save(skuAttribute);
        return RespResult.success();
    }

    /**
     * 修改属性
     */
    @PutMapping
    public RespResult update(@RequestBody SkuAttribute skuAttribute){
        skuAttributeService.updateById(skuAttribute);
        return RespResult.success();
    }

    /**
     * 删除属性
     */
    @DeleteMapping("/{id}")
    public RespResult delete(@PathVariable Integer id){
        skuAttributeService.removeById(id);
        return RespResult.success();
    }

    /**
     * 根据分类id查询属性集合
     */
    @GetMapping("/category/{id}")
    public RespResult<List<SkuAttribute>> queryAttrByCategoryId(@PathVariable Integer id){
        List<SkuAttribute> skuAttributes = skuAttributeService.queryAttrByCategoryId(id);
        return RespResult.success(skuAttributes);
    }
}
