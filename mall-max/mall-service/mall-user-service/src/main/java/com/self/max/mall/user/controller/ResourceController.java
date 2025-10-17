package com.self.max.mall.user.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.self.max.util.RespResult;
import com.self.max.mall.user.model.Resource;
import com.self.max.mall.user.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/resource")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    /**
     * 获取资源列表
     * @param resource
     * @return
     */
    @PostMapping("/search")
    public RespResult<List<Resource>> queryList(@RequestBody Resource resource){
        List<Resource> resources= resourceService.queryList(resource);
        return RespResult.success(resources);
    }

    /**
     * 获取资源列表
     * @param resource
     * @param page
     * @param size
     * @return
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<Page<Resource>> queryListPage(@RequestBody Resource resource,
                                                    @PathVariable Long page,
                                                    @PathVariable Long size){
        Page<Resource> resources= resourceService.queryListPage(resource,page,size);
        return RespResult.success(resources);
    }

    /**
     * 获取资源
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public RespResult<Resource> queryById(@PathVariable Integer id){
        Resource resource=resourceService.getResourceById(id);
        return RespResult.success(resource);
    }

    /**
     * 添加资源
     * @param resource
     * @return
     */
    @PostMapping
    public RespResult<Void> addResource(@RequestBody Resource resource){
        resource.setCreateTime(LocalDateTime.now());
        resourceService.save(resource);
        return RespResult.success();
    }

    /**
     * 修改资源
     * @param resource
     * @return
     */
    @PutMapping
    public RespResult<Void> updateResource(@RequestBody Resource resource){
        resourceService.updateById(resource);
        return RespResult.success();
    }

    /**
     * 删除资源
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public RespResult<Void> delete(@PathVariable Integer id){
        resourceService.deleteById(id);
        return RespResult.success();
    }
}
