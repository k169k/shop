package com.self.max.mall.user.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "user")
public class User {
    private Integer id;//Id主键
    private String name;//名称
    private String username;//用户名
    private String password;//密码
    private String email;//邮箱
    private String pic;//头像
    private String info;//描述
    private LocalDateTime createTime;//创建时间
    private LocalDateTime loginTime;//最后修改时间
    private Integer status;//状态

    private List<Role> Roles;
}
