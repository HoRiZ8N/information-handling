package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.Symbol;
import com.inno.informationhandling.entity.SymbolType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import com.inno.informationhandling.exception.TextHandlingException;

public class WordParser extends AbstractTextParser {

    private static final WordParser INSTANCE = new WordParser();

    private WordParser() {
    }

    public static WordParser getInstance() {
        return INSTANCE;
    }

    @Override
    public TextComponent parse(String text) throws TextHandlingException {
        if (text == null) {
            throw new TextHandlingException("Word text cannot be null");
        }
        TextComposite word = new TextComposite(ComponentType.WORD);
        for (char c : text.toCharArray()) {
            word.add(new Symbol(c, SymbolType.LETTER));
        }
        logger.debug("Parsed word: {}", text);
        return word;
    }
}
