package com.inno.informationhandling.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextCompositeTest {

    @Test
    void testCompositeCollect() {
        TextComposite sentence = new TextComposite(ComponentType.SENTENCE);

        TextComposite lexeme1 = new TextComposite(ComponentType.LEXEME);
        TextComposite word1 = new TextComposite(ComponentType.WORD);
        word1.add(new Symbol('H', SymbolType.LETTER));
        word1.add(new Symbol('i', SymbolType.LETTER));
        lexeme1.add(word1);

        TextComposite lexeme2 = new TextComposite(ComponentType.LEXEME);
        TextComposite word2 = new TextComposite(ComponentType.WORD);
        word2.add(new Symbol('J', SymbolType.LETTER));
        word2.add(new Symbol('o', SymbolType.LETTER));
        word2.add(new Symbol('e', SymbolType.LETTER));
        lexeme2.add(word2);
        lexeme2.add(new Symbol('!', SymbolType.PUNCTUATION));

        sentence.add(lexeme1);
        sentence.add(lexeme2);

        assertEquals("Hi Joe!", sentence.collect());
    }

    @Test
    void testGetComponentsUnmodifiable() {
        TextComposite composite = new TextComposite(ComponentType.TEXT);
        composite.add(new TextComposite(ComponentType.PARAGRAPH));

        try {
            composite.getComponents().add(new TextComposite(ComponentType.PARAGRAPH));
        } catch (UnsupportedOperationException e) {
            // expected
        }

        assertEquals(1, composite.getComponents().size());
    }

    @Test
    void testSymbolCollect() {
        Symbol symbol = new Symbol('A', SymbolType.LETTER);
        assertEquals("A", symbol.collect());
        assertEquals(SymbolType.LETTER, symbol.getSymbolType());
        assertEquals('A', symbol.getValue());
    }

    @Test
    void testSymbolHasNoChildren() {
        Symbol symbol = new Symbol('.', SymbolType.PUNCTUATION);
        assertNotNull(symbol.getComponents());
        assertTrue(symbol.getComponents().isEmpty());
    }

    @Test
    void testEmptyComposite() {
        TextComposite composite = new TextComposite(ComponentType.TEXT);
        assertEquals("", composite.collect());
        assertTrue(composite.getComponents().isEmpty());
    }

    @Test
    void testToStringEqualsCollect() {
        TextComposite word = new TextComposite(ComponentType.WORD);
        word.add(new Symbol('O', SymbolType.LETTER));
        word.add(new Symbol('K', SymbolType.LETTER));

        assertEquals(word.collect(), word.toString());
        assertEquals("OK", word.toString());
    }

    @Test
    void testSymbolGetTypeReturnsNull() {
        Symbol symbol = new Symbol('x', SymbolType.LETTER);
        assertEquals(null, symbol.getType());
    }

    @Test
    void testSymbolToStringEqualsCollect() {
        Symbol symbol = new Symbol('!', SymbolType.PUNCTUATION);
        assertEquals(symbol.collect(), symbol.toString());
        assertEquals("!", symbol.toString());
    }
}
