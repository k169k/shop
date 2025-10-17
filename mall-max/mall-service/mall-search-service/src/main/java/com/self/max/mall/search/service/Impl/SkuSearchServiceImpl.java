package com.self.max.mall.search.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.self.max.mall.search.mapper.SkuSearchMapper;
import com.self.max.mall.search.model.SkuEs;
import com.self.max.mall.search.service.SkuSearchService;
import io.netty.util.internal.StringUtil;
import org.apache.ibatis.mapping.ResultMap;
import org.apache.lucene.search.TotalHits;
import org.apache.lucene.util.QueryBuilder;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.*;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilder;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.ParsedStringTerms;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.*;

@Service
public class SkuSearchServiceImpl implements SkuSearchService {

    @Autowired
    private SkuSearchMapper skuSearchMapper;
    @Autowired
    private RestHighLevelClient restHighLevelClient;

    //搜索
    @Override
    public Map<String, Object> search(Map<String, Object> params) throws IOException {
        Map<String,Object> result = new HashMap<>();
        SearchRequest searchRequest = new SearchRequest("mallsearch");
        SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();
        //名称
        BoolQueryBuilder boolQueryBuilder = condition(params);
        //获取分类情况和品牌情况
        group(searchSourceBuilder, params);
        searchSourceBuilder.from(getPage(params));
        searchSourceBuilder.size(5);
        searchSourceBuilder.query(boolQueryBuilder);
        searchRequest.source(searchSourceBuilder);
        SearchResponse searchResponse = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        //分析分组结果
        Aggregations aggregations = searchResponse.getAggregations();
        parseGroup(aggregations,result);
        parseAttr(result);
        //分析查询结果
        SearchHits hits = searchResponse.getHits();
        TotalHits totalHits = hits.getTotalHits();
        SearchHit[] hits1 = hits.getHits();
        List<SkuEs> list = new ArrayList<>();
        for (SearchHit documentFields : hits1) {
            String json = documentFields.getSourceAsString();
            SkuEs skuEs = JSON.parseObject(json, SkuEs.class);
            list.add(skuEs);
        }
        if (totalHits != null) {
            result.put("total",totalHits.value);
            result.put("list",list);
        }
        return result;
    }

    /**
     * 将属性信息合并成对象
     */
    public void parseAttr(Map<String,Object>  result){
        //获取attrMaps
        String attrMaps = result.get("attrMaps").toString();
        if(attrMaps!=null){
            Map<String, Set<String>> allMaps = new HashMap<>();

            try {
                // 直接解析为List<Map>，避免二次解析
                List<Map<String, String>> groupList = JSON.parseObject(attrMaps, List.class);

                for (Map<String, String> map : groupList) {
                    map.forEach((key, value) -> {
                        // 使用computeIfAbsent简化代码
                        allMaps.computeIfAbsent(key, k -> new HashSet<>()).add(value);
                    });
                }
            } catch (JSONException e) {
                // 处理JSON解析异常
                System.err.println("JSON解析错误: " + e.getMessage());
                // 可以根据业务需求选择抛出异常或返回空集合
                // throw new RuntimeException("解析属性失败", e);
            } catch (ClassCastException e) {
                // 处理类型转换异常
                System.err.println("类型转换错误: " + e.getMessage());
            }
            result.put("attrMaps",allMaps);
        }
    }
    //分组结果解析
    public void parseGroup( Aggregations aggregations,Map<String,Object> result){
        for (Aggregation aggregation : aggregations) {
            ParsedStringTerms terms = (ParsedStringTerms) aggregation;
            List<String> values = new ArrayList<>();
            terms.getBuckets().forEach(bucket -> {
                values.add(bucket.getKeyAsString());
            });
            result.put(aggregation.getName(),values);
        }
    }

    //条件
    public BoolQueryBuilder condition(Map<String,Object> params){
        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
        //组合查询
        if(params!=null&& !params.isEmpty()){
            //名称
            if(params.get("name")!=""&& params.get("name")!=null){
                QueryStringQueryBuilder nameQuery=QueryBuilders.queryStringQuery(params.get("name").toString()).field("name");
                boolQueryBuilder.must(nameQuery);
            }
            //分类
            if(params.get("category")!=""&& params.get("category")!=null){
                QueryStringQueryBuilder categoryQuery=QueryBuilders.queryStringQuery(params.get("category").toString()).field("categoryName");
                boolQueryBuilder.must(categoryQuery);
            }
            // 品牌
            if(params.get("brand")!=""&& params.get("brand")!=null){
                QueryStringQueryBuilder brandQuery=QueryBuilders.queryStringQuery(params.get("brand").toString()).field("brandName");
                boolQueryBuilder.must(brandQuery);
            }
            //价格 price=0-100元 100-300元 300-500元 500元以上
            if(params.get("price")!=""&& params.get("price")!=null){
                String[] split = params.get("price").toString().replace("元", "").replace("以上", "").split("-");
                RangeQueryBuilder rangeQueryBuilder = QueryBuilders.rangeQuery("price").gt(Integer.valueOf(split[0]));
                if(split.length==2){
                    rangeQueryBuilder.lte(Integer.valueOf(split[1]));
                }
                boolQueryBuilder.must(rangeQueryBuilder);
            }

            //属性
            params.entrySet().forEach(entry -> {
                if(entry.getKey().startsWith("attr_")){
                    String s = "attrMaps." + entry.getKey().replaceFirst("attr_", "") + ".keyword";
                    TermsQueryBuilder termsQueryBuilder = QueryBuilders.termsQuery(s, entry.getValue());
                    boolQueryBuilder.must(termsQueryBuilder);

                }
            });

        }


        return boolQueryBuilder;
    }

    //获取分页参数
    public int getPage(Map<String,Object> params){
        try {
            Object page = params.get("page");
            return Integer.parseInt(page.toString())-1;
        }catch (Exception e){
            return 0;
        }
    }
    //分组
    public void group(SearchSourceBuilder searchSourceBuilder,Map<String,Object> params){
        if(params.get("category")==""|| params.get("category")==null){
            searchSourceBuilder.aggregation(
                    AggregationBuilders
                            .terms("categoryList")
                            .field("categoryName")
                            .size(100)
            );
        }

        // 品牌
        if(params.get("brand")==""|| params.get("brand")==null){
            searchSourceBuilder.aggregation(
                    AggregationBuilders
                            .terms("brandList")
                            .field("brandName")
                            .size(100)
            );
        }

        //属性
        searchSourceBuilder.aggregation(
                AggregationBuilders
                        .terms("attrMaps")
                        .field("skuAttribute.keyword")
                        .size(10000)
        );

    }


    //添加
    @Override
    public void add(SkuEs skuEs) {
        String skuAttribute = skuEs.getSkuAttribute();
        if(!skuAttribute.isEmpty()){
            Map<String,String> map = new HashMap<>();
            String[] strings = skuAttribute.split(";");
            for (String string : strings) {
                String[] strings1 = string.split(":");
                map.put(strings1[0],strings1[1]);
            }
            skuEs.setAttrMap(map);
        }
        skuSearchMapper.save(skuEs);
    }

    //删除
    @Override
    public void delete(String id) {
        skuSearchMapper.deleteById(id);
    }
}
