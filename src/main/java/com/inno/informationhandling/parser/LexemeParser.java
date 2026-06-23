package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.ComponentType;
import com.inno.informationhandling.entity.Symbol;
import com.inno.informationhandling.entity.SymbolType;
import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.entity.TextComposite;
import com.inno.informationhandling.exception.TextHandlingException;
import com.inno.informationhandling.util.RegexConstants;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LexemeParser extends AbstractTextParser {

    private static final LexemeParser INSTANCE = new LexemeParser();
    private static final Pattern WORD_REGEX = Pattern.compile(RegexConstants.WORD_PATTERN);

    private LexemeParser() {
        setSuccessor(WordParser.getInstance());
    }

    public static LexemeParser getInstance() {
        return INSTANCE;
    }

    @Override
    public TextComponent parse(String text) throws TextHandlingException {
        if (text == null) {
            throw new TextHandlingException("Lexeme text cannot be null");
        }
        TextComposite lexeme = new TextComposite(ComponentType.LEXEME);
        Matcher matcher = WORD_REGEX.matcher(text);
        int lastEnd = 0;

        while (matcher.find()) {
            for (int i = lastEnd; i < matcher.start(); i++) {
                lexeme.add(new Symbol(text.charAt(i), SymbolType.PUNCTUATION));
            }
            lexeme.add(getSuccessor().parse(matcher.group()));
            lastEnd = matcher.end();
        }

        for (int i = lastEnd; i < text.length(); i++) {
            lexeme.add(new Symbol(text.charAt(i), SymbolType.PUNCTUATION));
        }

        logger.debug("Parsed lexeme: {}", text);
        return lexeme;
    }
}
