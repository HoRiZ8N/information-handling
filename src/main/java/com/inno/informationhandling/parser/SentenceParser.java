package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.util.RegexConstants;

public class SentenceParser extends AbstractTextParser {

    private static final SentenceParser INSTANCE = new SentenceParser();

    private SentenceParser() {
        setSuccessor(LexemeParser.getInstance());
    }

    public static SentenceParser getInstance() {
        return INSTANCE;
    }

    @Override
    public TextComponent parse(String text) throws TextHandlingException {
        if (text == null) {
            throw new TextHandlingException("Sentence text cannot be null");
        }
        TextComposite sentence = new TextComposite(ComponentType.SENTENCE);
        String[] lexemes = text.split(RegexConstants.LEXEME_SPLIT);

        for (String lexeme : lexemes) {
            if (!lexeme.isEmpty()) {
                sentence.add(getSuccessor().parse(lexeme));
            }
        }

        logger.debug("Parsed sentence with {} lexemes", sentence.getComponents().size());
        return sentence;
    }
}
