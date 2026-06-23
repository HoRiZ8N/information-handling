package com.inno.informationhandling.util;

public final class RegexConstants {

    public static final String PARAGRAPH_SPLIT = "\\s*\\n\\s*\\n\\s*";

    public static final String SENTENCE_SPLIT = "(?<=[.!?])\\s+";

    public static final String LEXEME_SPLIT = "\\s+";

    public static final String WORD_PATTERN = "[a-zA-Zа-яА-ЯёЁ]+";

    private RegexConstants() {
    }
}
