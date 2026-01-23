package com.exercise.kruskal_algorithm.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kruskal")
public record KruskalProperties(KruskalImplementation implementation) {}