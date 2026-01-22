package com.exercise.kruskal_algorithm.configuration;

import com.exercise.kruskal_algorithm.service.KruskalService;
import com.exercise.kruskal_algorithm.service.KruskalServiceImpl;
import com.exercise.prim_algorithm.service.PrimService;
import com.exercise.prim_algorithm.service.PrimServicePriorityQueueImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public KruskalService primService() {
        return new KruskalServiceImpl();
    }
}
