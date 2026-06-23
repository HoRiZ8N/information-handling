package com.inno.informationhandling;

import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.parser.TextParser;
import com.inno.informationhandling.service.TextService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            String text = readResource("input.txt");
            TextParser parser = TextParser.getInstance();
            TextComponent parsedText = parser.parse(text);

            logger.info("=== Restored text ===");
            logger.info("\n{}", parsedText.collect());

            TextService service = new TextService();

            long letterCount = service.countLetters(parsedText);
            long symbolCount = service.countSymbols(parsedText);
            logger.info("=== Counts ===");
            logger.info("Letters: {}, Total symbols: {}", letterCount, symbolCount);

            logger.info("=== Task 1: Max sentences with same word ===");
            int maxSentences = service.findMaxSentencesWithSameWord(parsedText);
            logger.info("Result: {}", maxSentences);

            logger.info("=== Task 2: Sentences sorted by letter 'a' count ===");
            List<TextComponent> sorted = service.sortSentencesByLetterCount(parsedText, 'a');
            for (int i = 0; i < sorted.size(); i++) {
                logger.info("{}. {}", i + 1, sorted.get(i).collect());
            }

            logger.info("=== Task 3: Swap first and last lexemes ===");
            TextComponent swapped = service.swapFirstAndLastLexemes(parsedText);
            logger.info("\n{}", swapped.collect());

        } catch (TextHandlingException e) {
            logger.error("Text handling error: {}", e.getMessage(), e);
        } catch (IOException e) {
            logger.error("IO error: {}", e.getMessage(), e);
        }
    }

    private static String readResource(String fileName) throws IOException, TextHandlingException {
        try (InputStream is = Main.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) {
                throw new TextHandlingException("Resource not found: " + fileName);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
