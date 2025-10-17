package com.self.max.mall.user.controller;

import com.self.max.util.RespResult;
import com.self.max.mall.user.model.Role;
import com.self.max.mall.user.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping
public class RoleController {

    @Autowired
    private RoleService roleService;
    /**
     * 获取角色列表
     * @param role
     * @return
     */
    @PostMapping("/search")
    public RespResult<List<Role>> queryList(Role role){
        List<Role> roles=roleService.queryList(role);
        return RespResult.success(roles);
    }

    /**
     * 获取角色列表
     * @param role
     * @param page
     * @param size
     * @return
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<List<Role>> queryList(
            @RequestBody Role role,
            @PathVariable Long page,
            @PathVariable Long size
    ){
        List<Role> roles=roleService.queryListPage(role,page,size);
        return RespResult.success(roles);
    }

    /**
     * 添加角色
     * @param role
     * @return
     */
    @PostMapping
    public RespResult<Void> addRole(@RequestBody Role role){
        role.setCreateTime(LocalDateTime.now());
        role.setUserCount(0);
        roleService.save(role);
        return RespResult.success();
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public RespResult<Void> delete(@PathVariable Integer id){
        roleService.deleteById(id);
        return RespResult.success();
    }

    /**
     * 查找角色
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public RespResult<Role> queryById(@PathVariable Integer id){
        Role role=roleService.getRoleById(id);
        return RespResult.success(role);
    }

    /**
     * 修改角色
     * @param role
     * @return
     */
    @PutMapping
    public RespResult<Void> updateRole(@RequestBody Role role){
        roleService.updateRoleById(role);
        return RespResult.success();
    }
}
