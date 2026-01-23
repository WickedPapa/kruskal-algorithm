package com.exercise.kruskal_algorithm;

import com.exercise.kruskal_algorithm.helper.KruskalHelper;
import com.exercise.kruskal_algorithm.service.KruskalService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RequiredArgsConstructor
public class KruskalAlgorithmApplication {

	private final KruskalService kruskalService;

	public static void main(String[] args) {
		SpringApplication.run(KruskalAlgorithmApplication.class, args);
	}

	@Bean
	public ApplicationRunner startupRunner() {
		return args -> kruskalService.printInfoCalculateMST(KruskalHelper.generateGraph());
	}
}
