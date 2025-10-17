package com.self.max.mall.pay.mq;

import com.alibaba.fastjson.JSON;
import com.self.max.mall.pay.model.PayLog;
import com.self.max.mall.pay.service.PayLogService;
import org.apache.rocketmq.spring.annotation.RocketMQTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

@RocketMQTransactionListener(txProducerGroup = "rocket")
public class TransactionListener implements RocketMQLocalTransactionListener {

    @Autowired
    private PayLogService payLogService;

    /**
     * 发送消息后调用
     * @param message 发送的消息
     * @param o 额外参数
     * @return
     */
    @Override
    public RocketMQLocalTransactionState executeLocalTransaction(Message message, Object o) {
        try {
            String s = new String(o.toString().getBytes(), StandardCharsets.UTF_8);
            PayLog payLog = JSON.parseObject(s, PayLog.class);
            payLogService.addPayLog(payLog);
        } catch (Exception e) {
            e.printStackTrace();
            return RocketMQLocalTransactionState.ROLLBACK;

        }
        return RocketMQLocalTransactionState.COMMIT;
    }

    /**
     * 超时回调
     * @param message
     * @return
     */
    @Override
    public RocketMQLocalTransactionState checkLocalTransaction(Message message) {
        return RocketMQLocalTransactionState.COMMIT;
    }
}
