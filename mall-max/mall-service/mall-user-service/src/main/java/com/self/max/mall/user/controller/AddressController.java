package com.self.max.mall.user.controller;

import com.self.max.util.RespResult;
import com.self.max.mall.user.model.Address;
import com.self.max.mall.user.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService AddressService;
    /**
     * 查询地址
     */
    @GetMapping("list")
    public RespResult<List<Address>> queryList(){
        String userName="lzm";
        return RespResult.success(AddressService.queryList(userName));
    }
}
