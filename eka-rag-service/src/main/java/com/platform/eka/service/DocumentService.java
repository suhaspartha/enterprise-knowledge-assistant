package com.platform.eka.service;

import com.platform.eka.model.Document;
import com.platform.eka.repository.DocumentRepository;
import com.platform.eka.util.TextChunker;
import com.platform.eka.util.TextExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final TextExtractor textExtractor;
    private final TextChunker textChunker;
    private final EmbeddingService embeddingService;
    private final DocumentRepository documentRepository;

    public void processDocument(MultipartFile file, String tenantId) {

        try {
            String text = textExtractor.extractText(file);
            List<String> chunks = textChunker.chunkText(text, 1000);
            int index = 0;
            List<Double> sampleEmbedding = embeddingService.generateEmbedding("Sample text");
            Map<String, Object> metadata = new HashMap<>();
            for (String chunk : chunks) {
                metadata.put("chunk_index", index);
                embeddingService.generateEmbedding(chunk);
                Document document = Document.builder()
                        .id(UUID.randomUUID())
                        .tenantId(tenantId)
                        .content(chunk)
                        .createdAt(LocalDateTime.now())
                        .embedding(sampleEmbedding)
                        .metadata(metadata)
                        .build();
                documentRepository.save(document);
                index++;
            }
        } catch (IOException e) {
            throw new RuntimeException("Document processing failed", e);
        }
    }
}
