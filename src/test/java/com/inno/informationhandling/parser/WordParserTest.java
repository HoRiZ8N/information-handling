package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.Symbol;
import com.inno.informationhandling.entity.SymbolType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WordParserTest {

    private static WordParser parser;

    @BeforeAll
    static void setUp() {
        parser = WordParser.getInstance();
    }

    @Test
    void testSingletonInstance() {
        WordParser first = WordParser.getInstance();
        WordParser second = WordParser.getInstance();
        assertEquals(first, second);
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(TextHandlingException.class, () -> parser.parse(null));
    }

    @Test
    void testParseWord() throws TextHandlingException {
        TextComponent result = parser.parse("Hello");

        assertEquals(ComponentType.WORD, result.getType());
        assertEquals(5, result.getComponents().size());
        assertEquals("Hello", result.collect());
    }

    @Test
    void testAllSymbolsAreLetters() throws TextHandlingException {
        TextComponent result = parser.parse("abc");

        for (TextComponent child : result.getComponents()) {
            Symbol symbol = (Symbol) child;
            assertEquals(SymbolType.LETTER, symbol.getSymbolType());
        }
    }

    @Test
    void testParseSingleCharacter() throws TextHandlingException {
        TextComponent result = parser.parse("A");

        assertEquals(1, result.getComponents().size());
        assertEquals("A", result.collect());
    }

    @Test
    void testParseEmptyString() throws TextHandlingException {
        TextComponent result = parser.parse("");

        assertEquals(ComponentType.WORD, result.getType());
        assertTrue(result.getComponents().isEmpty());
        assertEquals("", result.collect());
    }

    @Test
    void testParseCyrillicWord() throws TextHandlingException {
        TextComponent result = parser.parse("Привет");

        assertEquals(6, result.getComponents().size());
        assertEquals("Привет", result.collect());
    }
}
