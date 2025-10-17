package com.self.max.mall.order.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("order_sku")
public class OrderSku {

    @TableId(type = IdType.AUTO)
    private String id;
    private String orderId;
    private String skuId;
    private String name;
    private Integer num;
    private Integer price;
    private Integer money;
    private String image;
}
