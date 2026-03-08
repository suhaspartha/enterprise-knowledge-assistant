package com.platform.eka.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.IntStream;

@Service
public class EmbeddingService {

    public List<Double> generateEmbedding(String text) {

        // Call embedding API
        // Parse JSON response
        // Return vector
        return IntStream.range(0, 1536)
                .mapToDouble(i -> Math.random())
                .boxed()
                .toList();
    }
}