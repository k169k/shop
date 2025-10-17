package com.self.max.mall.goods.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.self.max.mall.goods.model.Sku;
import feign.Param;
import org.apache.ibatis.annotations.Update;

public interface SkuMapper extends BaseMapper<Sku> {

    /**
     * 库存递减
     */
    @Update("update sku set num=num-#{num} where id=#{id} and num>=#{num}")
    int dCount(@Param("id") String id,@Param("num")Integer num);
}
