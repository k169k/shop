package com.self.max.mall.user.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.user.mapper.ResourceMapper;
import com.self.max.mall.user.mapper.RoleResourceMapper;
import com.self.max.mall.user.model.Resource;
import com.self.max.mall.user.model.RoleResource;
import com.self.max.mall.user.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.AbstractCollection;
import java.util.List;

@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource> implements ResourceService {

    @Autowired
    private ResourceMapper resourceMapper;
    @Autowired
    private RoleResourceMapper roleResourceMapper;
    /**
     * 查询列表
     * @param resource
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<Resource> queryListPage(Resource resource, Long page, Long size) {
        QueryWrapper<Resource> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(resource.getName()!=null&& !resource.getName().isEmpty(),"name", resource.getName());
        return resourceMapper.selectPage(new Page<Resource>(page,size),queryWrapper);
    }

    /**
     * 查询列表
     * @param resource
     * @return
     */
    @Override
    public List<Resource> queryList(Resource resource) {
        QueryWrapper<Resource> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(resource.getName()!=null&& !resource.getName().isEmpty(),"name", resource.getName());
        return resourceMapper.selectList(queryWrapper);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    @Override
    public Resource getResourceById(Integer id) {
        return resourceMapper.selectById(id);
    }

    /**
     * 删除
     * @param id
     */
    @Override
    public void deleteById(Integer id) {
        resourceMapper.deleteById(id);
        roleResourceMapper.delete(new QueryWrapper<RoleResource>().eq("resource_id", id));
    }
}
