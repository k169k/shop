package com.self.max.mall.goods.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.Brand;
import com.self.max.mall.goods.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brand")
public class BrandController {

    @Autowired
    private BrandService brandService;
    /**
     * 增加方法
     */
    @PostMapping
    public RespResult add(@RequestBody Brand brand){
        brand.setStatus(1);
        brandService.save(brand);
        return RespResult.success();
    }

    /**
     * 修改方法
     */
    @PutMapping
    public RespResult update(@RequestBody Brand brand){
        brandService.updateById(brand);
        return RespResult.success();
    }

    /**
     * 删除方法
     */
    @DeleteMapping("/{id}")
    public RespResult delete(@PathVariable Integer id){
        brandService.removeById(id);
        return RespResult.success();
    }

    /**
     * 查询方法
     */
    @PostMapping("/search")
    public RespResult<List<Brand>> queryList(@RequestBody Brand brand){
        List<Brand> brands = brandService.queryList(brand);
        return RespResult.success(brands);
    }

    /**
     * 查询方法
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<List<Brand>> queryList(
            @RequestBody Brand brand,
            @PathVariable Long page,
            @PathVariable Long size){
        Page<Brand> pageInfo = brandService.queryListPage(brand,page,size);
        return RespResult.success(pageInfo);
    }

    /**
     * 查询方法
     */
    @GetMapping("/{id}")
    public RespResult<Brand> queryById(@PathVariable Integer id){
        Brand brand = brandService.getById(id);
        return RespResult.success(brand);
    }

    /**
     * 根据分类id查询品牌
     */
    @GetMapping("/category/{id}")
    public RespResult<List<Brand>> queryBrandsByCategoryId(@PathVariable Integer id){
        List<Brand> brands = brandService.queryByCategoryId(id);
        return RespResult.success(brands);
    }
}
