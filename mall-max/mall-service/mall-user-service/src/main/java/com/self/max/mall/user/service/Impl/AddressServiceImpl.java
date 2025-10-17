package com.self.max.mall.user.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.user.mapper.AddressMapper;
import com.self.max.mall.user.model.Address;
import com.self.max.mall.user.service.AddressService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address> implements AddressService {

    @Autowired
    private AddressMapper addressMapper;

    /**
     * 查询用户地址列表
     * @param userName
     * @return
     */
    @Override
    public List<Address> queryList(String userName) {
        QueryWrapper<Address> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", userName);
        return addressMapper.selectList(queryWrapper);
    }
}
