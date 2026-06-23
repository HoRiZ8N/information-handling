package com.inno.informationhandling.service;

import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.parser.TextParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextServiceTest {

    private static TextService service;
    private static TextParser parser;

    @BeforeAll
    static void setUp() {
        service = new TextService();
        parser = TextParser.getInstance();
    }

    @Test
    void testCountLetters() throws TextHandlingException {
        TextComponent text = parser.parse("Hello world.");
        long letters = service.countLetters(text);
        assertEquals(10, letters);
    }

    @Test
    void testCountSymbols() throws TextHandlingException {
        TextComponent text = parser.parse("Hi!");
        long symbols = service.countSymbols(text);
        assertEquals(3, symbols);
    }

    @Test
    void testCountLettersWithRussian() throws TextHandlingException {
        TextComponent text = parser.parse("Привет мир.");
        long letters = service.countLetters(text);
        assertEquals(9, letters);
    }

    @Test
    void testFindMaxSentencesWithSameWord() throws TextHandlingException {
        String input = "The cat sat. The dog ran. The bird flew.";
        TextComponent text = parser.parse(input);

        int max = service.findMaxSentencesWithSameWord(text);
        assertEquals(3, max);
    }

    @Test
    void testFindMaxSentencesNoCommonWords() throws TextHandlingException {
        String input = "Hello. Goodbye.";
        TextComponent text = parser.parse(input);

        int max = service.findMaxSentencesWithSameWord(text);
        assertEquals(1, max);
    }

    @Test
    void testSortSentencesByLetterCount() throws TextHandlingException {
        String input = "Bbb. Aaa aaa. A.";
        TextComponent text = parser.parse(input);

        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'a');

        assertEquals("Bbb.", sorted.get(0).collect());
        assertEquals("A.", sorted.get(1).collect());
        assertEquals("Aaa aaa.", sorted.get(2).collect());
    }

    @Test
    void testSortSentencesCaseInsensitive() throws TextHandlingException {
        String input = "AAA. aaa aaa.";
        TextComponent text = parser.parse(input);

        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'a');

        assertEquals("AAA.", sorted.get(0).collect());
        assertEquals("aaa aaa.", sorted.get(1).collect());
    }

    @Test
    void testSwapFirstAndLastLexemes() throws TextHandlingException {
        String input = "Hello beautiful world.";
        TextComponent text = parser.parse(input);

        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        assertEquals("world. beautiful Hello", swapped.collect());
    }

    @Test
    void testSwapPreservesSentenceLength() throws TextHandlingException {
        String input = "It has survived not only five centuries unchanged.";
        TextComponent text = parser.parse(input);

        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        String original = text.collect();
        String swappedStr = swapped.collect();
        assertEquals(original.length(), swappedStr.length());
    }

    @Test
    void testSwapSingleLexemeSentence() throws TextHandlingException {
        String input = "Bye.";
        TextComponent text = parser.parse(input);

        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        assertEquals("Bye.", swapped.collect());
    }

    @Test
    void testSwapTwoLexemeSentence() throws TextHandlingException {
        String input = "Hello world.";
        TextComponent text = parser.parse(input);

        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        assertEquals("world. Hello", swapped.collect());
    }

    @Test
    void testSwapMultipleSentences() throws TextHandlingException {
        String input = "First second third. Alpha beta gamma.";
        TextComponent text = parser.parse(input);

        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        assertEquals("third. second First gamma. beta Alpha", swapped.collect());
    }

    @Test
    void testSwapDoesNotSwapInText() throws TextHandlingException {
        String input = "First second third.";
        TextComponent text = parser.parse(input);
        TextComponent swapped = service.swapFirstAndLastLexemes(text);

        assertEquals("third. second First", swapped.collect());
    }

    @Test
    void testCountLettersOnlyPunctuation() throws TextHandlingException {
        TextComponent text = parser.parse("...");
        long letters = service.countLetters(text);
        assertEquals(0, letters);
    }

    @Test
    void testFindMaxSentencesCaseInsensitive() throws TextHandlingException {
        String input = "The cat sat. the dog ran.";
        TextComponent text = parser.parse(input);

        int max = service.findMaxSentencesWithSameWord(text);
        assertEquals(2, max);
    }

    @Test
    void testSortSentencesByAbsentLetter() throws TextHandlingException {
        String input = "Hello. World.";
        TextComponent text = parser.parse(input);

        List<TextComponent> sorted = service.sortSentencesByLetterCount(text, 'z');

        assertEquals(2, sorted.size());
    }
}
