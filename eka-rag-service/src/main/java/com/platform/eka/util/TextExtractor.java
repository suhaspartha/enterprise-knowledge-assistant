package com.platform.eka.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class TextExtractor {

    public String extractText(MultipartFile file) throws IOException {

        String filename = file.getOriginalFilename();

        if (filename != null) {
            if (filename.endsWith(".pdf")) {

                PDDocument document = PDDocument.load(file.getInputStream());
                PDFTextStripper stripper = new PDFTextStripper();
                String text = stripper.getText(document);
                document.close();

                return text;
            }

            if (filename.endsWith(".txt")) {
                return new String(file.getBytes());
            }
        }

        throw new IllegalArgumentException("Unsupported file type");
    }
}