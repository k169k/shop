package com.self.max.mall.pay.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.self.max.mall.pay.model.PayLog;

public interface PayLogService extends IService<PayLog> {

    void addPayLog(PayLog payLog);
}
