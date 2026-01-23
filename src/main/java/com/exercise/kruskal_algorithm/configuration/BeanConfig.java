package com.exercise.kruskal_algorithm.configuration;

import com.exercise.kruskal_algorithm.service.KruskalService;
import com.exercise.kruskal_algorithm.service.KruskalServiceImpl;
import com.exercise.kruskal_algorithm.service.KruskalServiceUnionFindImpl;
import lombok.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(KruskalProperties.class)
public class BeanConfig {

    @Bean
    public KruskalService kruskalService(KruskalProperties properties) {
        return switch (properties.implementation()) {
            case SIMPLE -> new KruskalServiceImpl();
            case UNION_FIND -> new KruskalServiceUnionFindImpl();
        };
    }
}
