package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParagraphParserTest {

    private static ParagraphParser parser;

    @BeforeAll
    static void setUp() {
        parser = ParagraphParser.getInstance();
    }

    @Test
    void testSingletonInstance() {
        ParagraphParser first = ParagraphParser.getInstance();
        ParagraphParser second = ParagraphParser.getInstance();
        assertEquals(first, second);
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(TextHandlingException.class, () -> parser.parse(null));
    }

    @Test
    void testParseSingleSentence() throws TextHandlingException {
        TextComponent result = parser.parse("Hello world.");

        assertEquals(ComponentType.PARAGRAPH, result.getType());
        assertEquals(1, result.getComponents().size());
        assertEquals("Hello world.", result.collect());
    }

    @Test
    void testParseMultipleSentences() throws TextHandlingException {
        TextComponent result = parser.parse("First sentence. Second sentence. Third.");

        assertEquals(ComponentType.PARAGRAPH, result.getType());
        assertEquals(3, result.getComponents().size());
    }

    @Test
    void testParseSentenceEndingWithExclamation() throws TextHandlingException {
        TextComponent result = parser.parse("Hello! Goodbye.");

        assertEquals(2, result.getComponents().size());
        assertEquals("Hello!", result.getComponents().get(0).collect());
        assertEquals("Goodbye.", result.getComponents().get(1).collect());
    }

    @Test
    void testParseSentenceEndingWithQuestion() throws TextHandlingException {
        TextComponent result = parser.parse("How? Why? Ok.");

        assertEquals(3, result.getComponents().size());
        assertEquals("How?", result.getComponents().get(0).collect());
        assertEquals("Why?", result.getComponents().get(1).collect());
        assertEquals("Ok.", result.getComponents().get(2).collect());
    }

    @Test
    void testWhitespaceNormalization() throws TextHandlingException {
        TextComponent result = parser.parse("Hello   world.\t\tGoodbye   world.");

        assertEquals("Hello world. Goodbye world.", result.collect());
    }

    @Test
    void testSentencesHaveCorrectType() throws TextHandlingException {
        TextComponent result = parser.parse("One. Two.");

        for (TextComponent sentence : result.getComponents()) {
            assertEquals(ComponentType.SENTENCE, sentence.getType());
        }
    }
}
