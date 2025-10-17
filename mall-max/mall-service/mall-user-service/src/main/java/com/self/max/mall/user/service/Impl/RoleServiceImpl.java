package com.self.max.mall.user.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.user.mapper.ResourceMapper;
import com.self.max.mall.user.mapper.RoleMapper;
import com.self.max.mall.user.mapper.RoleResourceMapper;
import com.self.max.mall.user.model.Resource;
import com.self.max.mall.user.model.Role;
import com.self.max.mall.user.model.RoleResource;
import com.self.max.mall.user.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private RoleResourceMapper roleResourceMapper;
    @Autowired
    private ResourceMapper resourceMapper;

    /**
     * 查询列表
     * @param role
     * @return
     */
    @Override
    public List<Role> queryList(Role role) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.like( "name", role.getName());
        List<Role> roles = roleMapper.selectList(queryWrapper);
        for (Role role1 : roles) {
            Integer id = role1.getId();
            List<Integer> resourceIds = roleResourceMapper.queryResourceIdsByRoleId(id);
            List<Resource> resources = resourceMapper.selectBatchIds(resourceIds);
            role1.setResources(resources);
        }
        return roles;
    }

    /**
     * 分页查询列表
     * @param role
     * @param page
     * @param size
     * @return
     */
    @Override
    public List<Role> queryListPage(Role role, Long page, Long size) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(role.getName() != null, "name", role.getName());
        List<Role> rolePage = roleMapper.selectPage(new Page<Role>(page, size), queryWrapper).getRecords();
        for (Role role1 : rolePage) {
            Integer id = role1.getId();
            List<Integer> resourceIds = roleResourceMapper.queryResourceIdsByRoleId(id);
            List<Resource> resources = resourceMapper.selectBatchIds(resourceIds);
            role1.setResources(resources);
        }
        return rolePage;
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    @Override
    public Role getRoleById(Integer id) {
        Role role = roleMapper.selectById(id);
        if (role != null) {
            List<Integer> resourceIds = roleResourceMapper.queryResourceIdsByRoleId(id);
            List<Resource> resources = resourceMapper.selectBatchIds(resourceIds);
            role.setResources(resources);
        }
        return role;
    }

    /**
     * 删除
     * @param id
     */
    @Override
    public void deleteById(Integer id) {
        roleMapper.deleteById(id);
        roleResourceMapper.delete(new QueryWrapper<RoleResource>().eq("role_id", id));
    }

    /**
     * 修改
     * @param role
     */
    @Override
    public void updateRoleById(Role role) {
        roleMapper.updateById(role);
        roleResourceMapper.delete(new QueryWrapper<RoleResource>().eq("role_id", role.getId()));
        List<Resource> resourceIds = role.getResources();
        for (Resource resource : resourceIds) {
            RoleResource roleResource = new RoleResource();
            roleResource.setRoleId(role.getId());
            roleResource.setResourceId(resource.getId());
            roleResourceMapper.insert(roleResource);
        }
    }
}
