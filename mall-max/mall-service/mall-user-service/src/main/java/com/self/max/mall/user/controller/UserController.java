package com.self.max.mall.user.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.self.max.util.RespResult;
import com.self.max.mall.user.model.User;
import com.self.max.mall.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 获取用户信息
     * @param user
     * @return
     */
    @PostMapping("/search")
    public RespResult<List<User>> queryList(@RequestBody User user){
        List<User> users=userService.queryList(user);
        return RespResult.success(users);
    }

    /**
     * 分页获取用户信息
     * @param user
     * @return
     */
    @PostMapping("/search/{page}/{size}")
    public RespResult<List<User>> queryList(@RequestBody User user,
                                            @PathVariable Long page,
                                            @PathVariable Long size){
        Page<User> users=userService.queryListPage(user,page,size);
        return RespResult.success(users);
    }

    /**
     * 获取用户信息
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public RespResult<User> queryById(@PathVariable Integer id){
        User user=userService.queryById(id);
        return RespResult.success(user);
    }

    /**
     * 添加用户信息
     * @param user
     * @return
     */
    @PostMapping
    public RespResult add(@RequestBody User user){
        user.setCreateTime(LocalDateTime.now());
        user.setLoginTime(LocalDateTime.now());
        userService.save(user);
        return RespResult.success();
    }

    /**
     * 修改用户信息
     * @param user
     * @return
     */
    @PutMapping
    public RespResult update(@RequestBody User user){
        userService.updateUserById(user);
        return RespResult.success();
    }

    /**
     * 删除用户信息
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public RespResult delete(@PathVariable Integer id){
        userService.removeUserById(id);
        return RespResult.success();
    }



}
