package com.self.max.mall.pay.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.self.max.mall.pay.mapper.PayLogMapper;
import com.self.max.mall.pay.model.PayLog;
import com.self.max.mall.pay.service.PayLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PayLogServiceImpl extends ServiceImpl<PayLogMapper, PayLog> implements PayLogService {

    @Autowired
    private PayLogMapper payLogMapper;

    @Override
    public void addPayLog(PayLog payLog) {
        payLogMapper.insert(payLog);
    }
}
