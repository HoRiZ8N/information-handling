package com.inno.informationhandling.parser;

import com.inno.informationhandling.entity.TextComponent;
import com.inno.informationhandling.exception.TextHandlingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractTextParser {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    private AbstractTextParser successor;

    protected void setSuccessor(AbstractTextParser successor) {
        this.successor = successor;
    }

    protected AbstractTextParser getSuccessor() {
        return successor;
    }

    public abstract TextComponent parse(String text) throws TextHandlingException;
}
