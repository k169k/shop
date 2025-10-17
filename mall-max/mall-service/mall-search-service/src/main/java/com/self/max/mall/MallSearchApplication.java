package com.self.max.mall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableElasticsearchRepositories(basePackages = "com.self.max.mall.search.mapper")
public class MallSearchApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(MallSearchApplication.class, args);
    }
}
