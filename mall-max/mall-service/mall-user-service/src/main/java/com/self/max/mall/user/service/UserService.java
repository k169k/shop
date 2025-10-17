package com.self.max.mall.user.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.user.model.User;

import java.util.List;

public interface UserService extends IService<User> {
    /**
     * 查询列表
     * @param user
     * @return
     */
    List<User> queryList(User user);

    /**
     * 分页查询
     * @param user
     * @param page
     * @param size
     * @return
     */
    Page<User> queryListPage(User user, Long page, Long size);

    /**
     * 根据id查询
     * @param id
     * @return
     */
    User queryById(Integer id);

    /**
     * 更新
     * @param user
     */
    void updateUserById(User user);

    /**
     * 删除
     * @param id
     */
    void removeUserById(Integer id);
}
