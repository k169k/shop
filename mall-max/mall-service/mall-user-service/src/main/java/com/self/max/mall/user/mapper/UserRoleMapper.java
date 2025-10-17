package com.self.max.mall.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.self.max.mall.user.model.UserRole;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserRoleMapper extends BaseMapper<UserRole> {
    /**
     * 根据用户id查询角色id列表
     * @param id
     * @return
     */
    @Select("select role_id from user_role where user_id = #{id}")
    List<Integer> selectIdsByUserId(Integer id);
}
