package com.self.max.mall.user.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.user.model.Resource;

import java.util.List;


public interface ResourceService extends IService<Resource> {

    /**
     * 分页查询列表
     * @param resource
     * @return
     */
    Page<Resource> queryListPage(Resource resource, Long page, Long size);

    /**
     * 查询列表
     * @param resource
     * @return
     */
    List<Resource> queryList(Resource resource);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    Resource getResourceById(Integer id);

    /**
     * 删除
     * @param id
     */
    void deleteById(Integer id);
}
