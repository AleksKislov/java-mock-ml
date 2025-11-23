package com.example.sentiment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class SentimentApplication {

    private static final Set<String> POSITIVE_WORDS = new HashSet<>(
            Arrays.asList("good", "great", "excellent", "happy", "love", "wonderful", "amazing", "fantastic")
    );

    private static final Set<String> NEGATIVE_WORDS = new HashSet<>(
            Arrays.asList("bad", "terrible", "hate", "awful", "horrible", "poor", "worst")
    );

    public static void main(String[] args) {
        SpringApplication.run(SentimentApplication.class, args);
    }

    @GetMapping("/sentiment")
    public Map<String, String> analyzeSentiment(@RequestParam String text) {
        String sentiment = mockSentimentAnalysis(text);
        Map<String, String> response = new HashMap<>();
        response.put("text", text);
        response.put("sentiment", sentiment);
        return response;
    }

    private String mockSentimentAnalysis(String text) {
        String lowerText = text.toLowerCase();
        long positiveCount = POSITIVE_WORDS.stream().filter(lowerText::contains).count();
        long negativeCount = NEGATIVE_WORDS.stream().filter(lowerText::contains).count();

        if (positiveCount > negativeCount) return "positive";
        if (negativeCount > positiveCount) return "negative";
        return "neutral";
    }
}