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

class LexemeParserTest {

    private static LexemeParser parser;

    @BeforeAll
    static void setUp() {
        parser = LexemeParser.getInstance();
    }

    @Test
    void testSingletonInstance() {
        LexemeParser first = LexemeParser.getInstance();
        LexemeParser second = LexemeParser.getInstance();
        assertEquals(first, second);
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(TextHandlingException.class, () -> parser.parse(null));
    }

    @Test
    void testParseWordWithoutPunctuation() throws TextHandlingException {
        TextComponent result = parser.parse("hello");

        assertEquals(ComponentType.LEXEME, result.getType());
        assertEquals(1, result.getComponents().size());
        assertEquals(ComponentType.WORD, result.getComponents().get(0).getType());
        assertEquals("hello", result.collect());
    }

    @Test
    void testParseWordWithTrailingPunctuation() throws TextHandlingException {
        TextComponent result = parser.parse("hello,");

        assertEquals(ComponentType.LEXEME, result.getType());
        assertEquals(2, result.getComponents().size());
        assertEquals(ComponentType.WORD, result.getComponents().get(0).getType());
        Symbol punctuation = (Symbol) result.getComponents().get(1);
        assertEquals(',', punctuation.getValue());
        assertEquals(SymbolType.PUNCTUATION, punctuation.getSymbolType());
        assertEquals("hello,", result.collect());
    }

    @Test
    void testParseWordWithLeadingPunctuation() throws TextHandlingException {
        TextComponent result = parser.parse("(hello");

        assertEquals(3, result.getComponents().size());
        Symbol leading = (Symbol) result.getComponents().get(0);
        assertEquals('(', leading.getValue());
        assertEquals(SymbolType.PUNCTUATION, leading.getSymbolType());
        assertEquals(ComponentType.WORD, result.getComponents().get(1).getType());
        assertEquals("(hello", result.collect());
    }

    @Test
    void testParseWordSurroundedByPunctuation() throws TextHandlingException {
        TextComponent result = parser.parse("(hello)");

        assertEquals(3, result.getComponents().size());
        Symbol opening = (Symbol) result.getComponents().get(0);
        assertEquals('(', opening.getValue());
        assertEquals(ComponentType.WORD, result.getComponents().get(1).getType());
        Symbol closing = (Symbol) result.getComponents().get(2);
        assertEquals(')', closing.getValue());
        assertEquals("(hello)", result.collect());
    }

    @Test
    void testParseOnlyPunctuation() throws TextHandlingException {
        TextComponent result = parser.parse("...");

        assertEquals(ComponentType.LEXEME, result.getType());
        assertEquals(3, result.getComponents().size());
        for (TextComponent child : result.getComponents()) {
            Symbol symbol = (Symbol) child;
            assertEquals('.', symbol.getValue());
            assertEquals(SymbolType.PUNCTUATION, symbol.getSymbolType());
        }
        assertEquals("...", result.collect());
    }

    @Test
    void testParseWordWithTrailingDot() throws TextHandlingException {
        TextComponent result = parser.parse("world.");

        assertEquals(2, result.getComponents().size());
        assertEquals("world", result.getComponents().get(0).collect());
        Symbol dot = (Symbol) result.getComponents().get(1);
        assertEquals('.', dot.getValue());
        assertEquals("world.", result.collect());
    }
}
