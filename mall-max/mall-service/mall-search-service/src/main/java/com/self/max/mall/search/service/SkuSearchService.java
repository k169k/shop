package com.self.max.mall.search.service;

import com.self.max.mall.search.model.SkuEs;

import java.io.IOException;
import java.util.Map;

public interface SkuSearchService {

    //搜索数据
    Map<String,Object> search(Map<String,Object> params) throws IOException;

    //增加索引
    void add(SkuEs skuEs);

    //删除索引
    void delete(String id);



}
