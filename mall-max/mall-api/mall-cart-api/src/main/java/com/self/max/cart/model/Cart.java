package com.self.max.cart.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Id;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cart implements Serializable {

    @Id
    private String _id;// 主键
    private String userName;// 用户名
    private String name;// 商品名称
    private String image;// 商品图片
    private String skuId;// 商品id
    private Integer price;// 商品价格
    private Integer num;// 商品数量
}
