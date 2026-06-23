package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SentenceParserTest {

    private static SentenceParser parser;

    @BeforeAll
    static void setUp() {
        parser = SentenceParser.getInstance();
    }

    @Test
    void testSingletonInstance() {
        SentenceParser first = SentenceParser.getInstance();
        SentenceParser second = SentenceParser.getInstance();
        assertEquals(first, second);
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(TextHandlingException.class, () -> parser.parse(null));
    }

    @Test
    void testParseSingleLexeme() throws TextHandlingException {
        TextComponent result = parser.parse("Hello.");

        assertEquals(ComponentType.SENTENCE, result.getType());
        assertEquals(1, result.getComponents().size());
        assertEquals("Hello.", result.collect());
    }

    @Test
    void testParseMultipleLexemes() throws TextHandlingException {
        TextComponent result = parser.parse("Hello beautiful world.");

        assertEquals(ComponentType.SENTENCE, result.getType());
        assertEquals(3, result.getComponents().size());
        assertEquals("Hello", result.getComponents().get(0).collect());
        assertEquals("beautiful", result.getComponents().get(1).collect());
        assertEquals("world.", result.getComponents().get(2).collect());
    }

    @Test
    void testParseMultipleSpaces() throws TextHandlingException {
        TextComponent result = parser.parse("Hello   world.");

        assertEquals(ComponentType.SENTENCE, result.getType());
        assertEquals(2, result.getComponents().size());
        assertEquals("Hello world.", result.collect());
    }

    @Test
    void testParseLexemesHaveCorrectType() throws TextHandlingException {
        TextComponent result = parser.parse("one two three");

        for (TextComponent lexeme : result.getComponents()) {
            assertEquals(ComponentType.LEXEME, lexeme.getType());
        }
    }
}
