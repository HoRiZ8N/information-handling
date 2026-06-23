package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.util.RegexConstants;

public class ParagraphParser extends AbstractTextParser {

    private static final ParagraphParser INSTANCE = new ParagraphParser();

    private ParagraphParser() {
        setSuccessor(SentenceParser.getInstance());
    }

    public static ParagraphParser getInstance() {
        return INSTANCE;
    }

    @Override
    public TextComponent parse(String text) throws TextHandlingException {
        if (text == null) {
            throw new TextHandlingException("Paragraph text cannot be null");
        }
        TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
        String normalized = text.replaceAll("\\s+", " ").trim();
        String[] sentences = normalized.split(RegexConstants.SENTENCE_SPLIT);

        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            if (!trimmed.isEmpty()) {
                paragraph.add(getSuccessor().parse(trimmed));
            }
        }

        logger.debug("Parsed paragraph with {} sentences", paragraph.getComponents().size());
        return paragraph;
    }
}
