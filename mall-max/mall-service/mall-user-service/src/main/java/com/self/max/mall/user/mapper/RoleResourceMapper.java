package com.self.max.mall.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.self.max.mall.user.model.RoleResource;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface RoleResourceMapper extends BaseMapper<RoleResource> {
    /**
     * 根据角色id查询资源id
     * @param id
     * @return
     */
    @Select("select resource_id from role_resource where role_id = #{id}")
    List<Integer> queryResourceIdsByRoleId(Integer id);
}
