package com.self.max.mall.goods.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.self.max.util.RespResult;
import com.self.max.mall.goods.model.Category;
import com.self.max.mall.goods.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;


    /**
     * 查询所有分类
     */
    @PostMapping("/search")
    public RespResult<List<Category>> queryList(@RequestBody Category category){
        List<Category> categories= categoryService.querylist(category);
        return RespResult.success(categories);
    }

    /**
     * 分页查询
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<List<Category>> queryList(
            @RequestBody Category category,
            @PathVariable Long page,
            @PathVariable Long size
    ){
        Page<Category> pageInfo = categoryService.queryListPage(category,page,size);
        return RespResult.success(pageInfo);
    }

    /**
     * 查询分类
     */
    @GetMapping("/{id}")
    public RespResult<Category> queryById(@PathVariable Integer id){
        Category category = categoryService.getById(id);
        return RespResult.success(category);
    }

    /**
     * 添加分类
     */
    @PostMapping
    public RespResult add(@RequestBody Category category){
        category.setStatus(1);
        categoryService.save(category);
        return RespResult.error();
    }

    /**
     * 修改分类
     */
    @PutMapping
    public RespResult update(@RequestBody Category category){
        categoryService.updateById(category);
        return RespResult.error();
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public RespResult delete(@PathVariable Integer id){
        categoryService.removeById(id);
        return RespResult.error();
    }

    /**
     * 根据父级id查子分类
     */
    @GetMapping("/parent/{id}")
    public RespResult<List<Category>> findByParentId(@PathVariable Integer id){
        return RespResult.success(categoryService.findByParentId(id));
    }
}
