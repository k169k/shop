package com.self.max.mall.goods.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Goods {

    //spu
    private Spu spu;
    //sku
    private List<Sku> skus;
}
