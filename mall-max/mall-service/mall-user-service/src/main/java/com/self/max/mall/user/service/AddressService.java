package com.self.max.mall.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.user.model.Address;

import java.util.List;

public interface AddressService extends IService<Address> {

    /**
     * 查询地址列表
     */
    List<Address> queryList(String userName);
}
