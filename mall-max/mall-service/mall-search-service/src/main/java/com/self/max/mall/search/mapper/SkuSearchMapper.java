package com.self.max.mall.search.mapper;

import com.self.max.mall.search.model.SkuEs;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;
import java.util.Objects;

public interface SkuSearchMapper extends ElasticsearchRepository<SkuEs,String> {

}
