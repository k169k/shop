package com.self.max.mall.user.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.user.mapper.RoleMapper;
import com.self.max.mall.user.mapper.UserMapper;
import com.self.max.mall.user.mapper.UserRoleMapper;
import com.self.max.mall.user.model.Role;
import com.self.max.mall.user.model.User;
import com.self.max.mall.user.model.UserRole;
import com.self.max.mall.user.service.RoleService;
import com.self.max.mall.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    /**
     * 查询用户列表
     * @param user
     * @return
     */
    @Override
    public List<User> queryList(User user) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(user.getName()!=null&& !user.getName().isEmpty(),"name", user.getName());
        List<User> users = userMapper.selectList(queryWrapper);
        if (users != null && !users.isEmpty()) {
            for (User user1 : users) {
                Integer id = user.getId();
                List<Integer> roleIds = userRoleMapper.selectIdsByUserId(id);
                List<Role> roles = roleMapper.selectBatchIds(roleIds);
                user1.setRoles(roles);
            }
        }
        return users;
    }

    /**
     * 分页查询用户列表
     * @param user
     * @param page
     * @param size
     * @return
     */
    @Override
    public Page<User> queryListPage(User user, Long page, Long size) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(user.getName() != null && !user.getName().isEmpty(), "name", user.getName());
        Page<User> userPage = userMapper.selectPage(new Page<User>(page, size), queryWrapper);
        if (userPage != null && !userPage.getRecords().isEmpty()) {
            for (User user1 : userPage.getRecords()) {
                Integer id = user1.getId();
                List<Integer> roleIds = userRoleMapper.selectIdsByUserId(id);
                List<Role> roles = roleMapper.selectBatchIds(roleIds);
                user1.setRoles(roles);
            }
        }
        return userPage;
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    @Override
    public User queryById(Integer id) {
        User user = userMapper.selectById(id);
        if (user != null) {
            List<UserRole> roleIds = userRoleMapper.selectList(new QueryWrapper<UserRole>().eq("user_id", id));
            List<Role> roles = roleMapper.selectList(new QueryWrapper<Role>().in("id", roleIds));
            user.setRoles(roles);
        }
        return user;
    }

    /**
     * 更新用户
     * @param user
     */
    @Override
    public void updateUserById(User user) {
        userMapper.updateById(user);
        userRoleMapper.delete(new QueryWrapper<UserRole>().eq("user_id", user.getId()));
        List<Role> roles = user.getRoles();
        for (Role role : roles) {
            UserRole userRole = new UserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(role.getId());
            userRoleMapper.insert(userRole);
        }
    }

    /**
     * 删除用户
     * @param id
     */
    @Override
    public void removeUserById(Integer id) {
        userMapper.deleteById(id);
        List<Integer> roleIds = userRoleMapper.selectIdsByUserId(id);
        List<Role> roles = roleMapper.selectBatchIds(roleIds);
        for (Role role : roles) {
            role.setUserCount(role.getUserCount() - 1);
            roleMapper.updateById(role);
        }
        userRoleMapper.delete(new QueryWrapper<UserRole>().eq("user_id", id));
    }
}
