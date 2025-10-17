package com.self.max.mall.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.user.model.Role;

import java.util.List;

public interface RoleService extends IService<Role> {
    /**
     * 查询列表
     * @param role
     * @return
     */
    List<Role> queryList(Role role);

    /**
     * 分页查询列表
     * @param role
     * @param page
     * @param size
     * @return
     */
    List<Role> queryListPage(Role role, Long page, Long size);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    Role getRoleById(Integer id);

    /**
     * 删除
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 修改
     * @param role
     */
    void updateRoleById(Role role);
}
