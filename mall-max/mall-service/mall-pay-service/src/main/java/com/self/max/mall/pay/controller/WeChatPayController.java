package com.self.max.mall.pay.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.self.max.util.RespResult;
import com.self.max.mall.pay.model.PayLog;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/payLog")
public class WeChatPayController {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;
    /**
     * 支付结果
     */
    @GetMapping("/payResult")
    public RespResult payResult(String payId){
        PayLog payLog=new PayLog(IdWorker.getIdStr(),1,"支付成功",payId,new Date());
        Message<String> message = MessageBuilder.withPayload(JSON.toJSONString(payLog)).build();
        rocketMQTemplate.sendMessageInTransaction("rocket","log",message,null);
        return RespResult.success();
    }
}
