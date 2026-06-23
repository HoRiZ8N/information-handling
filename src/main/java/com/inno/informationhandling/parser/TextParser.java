package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.util.RegexConstants;

public class TextParser extends AbstractTextParser {

    private static final TextParser INSTANCE = new TextParser();

    private TextParser() {
        setSuccessor(ParagraphParser.getInstance());
    }

    public static TextParser getInstance() {
        return INSTANCE;
    }

    @Override
    public TextComponent parse(String text) throws TextHandlingException {
        if (text == null) {
            throw new TextHandlingException("Input text cannot be null");
        }
        TextComposite textComposite = new TextComposite(ComponentType.TEXT);
        String[] paragraphs = text.split(RegexConstants.PARAGRAPH_SPLIT);

        for (String paragraph : paragraphs) {
            String trimmed = paragraph.trim();
            if (!trimmed.isEmpty()) {
                textComposite.add(getSuccessor().parse(trimmed));
            }
        }

        logger.info("Parsed text with {} paragraphs", textComposite.getComponents().size());
        return textComposite;
    }
}
