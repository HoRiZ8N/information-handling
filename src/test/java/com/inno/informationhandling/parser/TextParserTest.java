package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TextParserTest {

    private static TextParser parser;

    @BeforeAll
    static void setUp() {
        parser = TextParser.getInstance();
    }

    @Test
    void testParseSimpleText() throws TextHandlingException {
        String input = "Hello world. Goodbye world.";
        TextComponent result = parser.parse(input);

        assertNotNull(result);
        assertEquals(ComponentType.TEXT, result.getType());
        assertEquals(1, result.getComponents().size());
    }

    @Test
    void testParseTwoParagraphs() throws TextHandlingException {
        String input = "First paragraph.\n\nSecond paragraph.";
        TextComponent result = parser.parse(input);

        assertEquals(ComponentType.TEXT, result.getType());
        assertEquals(2, result.getComponents().size());
    }

    @Test
    void testParseSentences() throws TextHandlingException {
        String input = "First sentence. Second sentence. Third sentence.";
        TextComponent result = parser.parse(input);

        TextComponent paragraph = result.getComponents().get(0);
        assertEquals(ComponentType.PARAGRAPH, paragraph.getType());
        assertEquals(3, paragraph.getComponents().size());
    }

    @Test
    void testParseLexemes() throws TextHandlingException {
        String input = "Hello beautiful world.";
        TextComponent result = parser.parse(input);

        TextComponent paragraph = result.getComponents().get(0);
        TextComponent sentence = paragraph.getComponents().get(0);
        assertEquals(ComponentType.SENTENCE, sentence.getType());
        assertEquals(3, sentence.getComponents().size());
    }

    @Test
    void testTextRestoration() throws TextHandlingException {
        String input = "It has survived. It was popularised.";
        TextComponent result = parser.parse(input);

        assertEquals("It has survived. It was popularised.", result.collect());
    }

    @Test
    void testTextRestorationWithMultipleParagraphs() throws TextHandlingException {
        String input = "First paragraph.\n\nSecond paragraph.";
        TextComponent result = parser.parse(input);

        assertEquals("First paragraph.\nSecond paragraph.", result.collect());
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(TextHandlingException.class, () -> parser.parse(null));
    }

    @Test
    void testSingletonInstance() {
        TextParser first = TextParser.getInstance();
        TextParser second = TextParser.getInstance();
        assertEquals(first, second);
    }

    @Test
    void testLexemeWithPunctuation() throws TextHandlingException {
        String input = "Hello, world!";
        TextComponent result = parser.parse(input);

        TextComponent paragraph = result.getComponents().get(0);
        TextComponent sentence = paragraph.getComponents().get(0);
        assertEquals(2, sentence.getComponents().size());
        assertEquals("Hello,", sentence.getComponents().get(0).collect());
        assertEquals("world!", sentence.getComponents().get(1).collect());
    }

    @Test
    void testWhitespaceNormalization() throws TextHandlingException {
        String input = "Hello   world.\t\tGoodbye   world.";
        TextComponent result = parser.parse(input);

        assertEquals("Hello world. Goodbye world.", result.collect());
    }

    @Test
    void testParseEmptyString() throws TextHandlingException {
        TextComponent result = parser.parse("");

        assertEquals(ComponentType.TEXT, result.getType());
        assertEquals(0, result.getComponents().size());
    }

    @Test
    void testParseThreeParagraphs() throws TextHandlingException {
        String input = "First.\n\nSecond.\n\nThird.";
        TextComponent result = parser.parse(input);

        assertEquals(3, result.getComponents().size());
    }
}
