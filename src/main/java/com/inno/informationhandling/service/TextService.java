package com.inno.informationhandling.service;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.Symbol;
import com.inno.informationhandling.entity.SymbolType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TextService {

    private static final Logger logger = LoggerFactory.getLogger(TextService.class);

    public long countLetters(TextComponent component) {
        if (component instanceof Symbol symbol) {
            return symbol.getSymbolType() == SymbolType.LETTER ? 1 : 0;
        }
        long count = 0;
        for (TextComponent child : component.getComponents()) {
            count += countLetters(child);
        }
        return count;
    }

    public long countSymbols(TextComponent component) {
        if (component instanceof Symbol) {
            return 1;
        }
        long count = 0;
        for (TextComponent child : component.getComponents()) {
            count += countSymbols(child);
        }
        return count;
    }

    public int findMaxSentencesWithSameWord(TextComponent text) {
        List<TextComponent> sentences = collectComponents(text, ComponentType.SENTENCE);
        Map<String, Set<Integer>> wordToSentenceIndices = new HashMap<>();

        for (int i = 0; i < sentences.size(); i++) {
            Set<String> words = extractUniqueWords(sentences.get(i));
            for (String word : words) {
                wordToSentenceIndices
                        .computeIfAbsent(word, k -> new HashSet<>())
                        .add(i);
            }
        }

        int max = 0;
        String maxWord = "";
        for (Map.Entry<String, Set<Integer>> entry : wordToSentenceIndices.entrySet()) {
            if (entry.getValue().size() > max) {
                max = entry.getValue().size();
                maxWord = entry.getKey();
            }
        }

        logger.info("Word '{}' appears in {} sentences (maximum)", maxWord, max);
        return max;
    }

    public List<TextComponent> sortSentencesByLetterCount(TextComponent text, char letter) {
        List<TextComponent> sentences = new ArrayList<>(collectComponents(text, ComponentType.SENTENCE));
        char lowerLetter = Character.toLowerCase(letter);

        sentences.sort(Comparator.comparingLong(s -> countLetterOccurrences(s, lowerLetter)));

        logger.info("Sorted {} sentences by occurrences of '{}'", sentences.size(), letter);
        return sentences;
    }

    public TextComponent swapFirstAndLastLexemes(TextComponent text) {
        TextComposite result = new TextComposite(ComponentType.TEXT);

        for (TextComponent paragraph : text.getComponents()) {
            TextComposite newParagraph = new TextComposite(ComponentType.PARAGRAPH);
            for (TextComponent sentence : paragraph.getComponents()) {
                newParagraph.add(swapLexemesInSentence(sentence));
            }
            result.add(newParagraph);
        }

        logger.info("Swapped first and last lexemes in all sentences");
        return result;
    }

    private TextComponent swapLexemesInSentence(TextComponent sentence) {
        List<TextComponent> lexemes = sentence.getComponents();
        if (lexemes.size() <= 1) {
            return sentence;
        }

        TextComposite newSentence = new TextComposite(ComponentType.SENTENCE);
        int lastIndex = lexemes.size() - 1;

        for (int i = 0; i < lexemes.size(); i++) {
            if (i == 0) {
                newSentence.add(lexemes.get(lastIndex));
            } else if (i == lastIndex) {
                newSentence.add(lexemes.get(0));
            } else {
                newSentence.add(lexemes.get(i));
            }
        }

        return newSentence;
    }

    private List<TextComponent> collectComponents(TextComponent root, ComponentType type) {
        List<TextComponent> result = new ArrayList<>();
        if (root.getType() == type) {
            result.add(root);
            return result;
        }
        for (TextComponent child : root.getComponents()) {
            result.addAll(collectComponents(child, type));
        }
        return result;
    }

    private Set<String> extractUniqueWords(TextComponent sentence) {
        Set<String> words = new HashSet<>();
        List<TextComponent> wordComponents = collectComponents(sentence, ComponentType.WORD);
        for (TextComponent word : wordComponents) {
            words.add(word.collect().toLowerCase());
        }
        return words;
    }

    private long countLetterOccurrences(TextComponent component, char lowerLetter) {
        if (component instanceof Symbol symbol) {
            return Character.toLowerCase(symbol.getValue()) == lowerLetter ? 1 : 0;
        }
        long count = 0;
        for (TextComponent child : component.getComponents()) {
            count += countLetterOccurrences(child, lowerLetter);
        }
        return count;
    }
}
