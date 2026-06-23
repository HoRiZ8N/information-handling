package com.inno.informationhandling.entity;

import java.util.Collections;
import java.util.List;

public class Symbol implements TextComponent {

    private final char value;
    private final SymbolType symbolType;

    public Symbol(char value, SymbolType symbolType) {
        this.value = value;
        this.symbolType = symbolType;
    }

    public char getValue() {
        return value;
    }

    public SymbolType getSymbolType() {
        return symbolType;
    }

    @Override
    public String collect() {
        return String.valueOf(value);
    }

    @Override
    public List<TextComponent> getComponents() {
        return Collections.emptyList();
    }

    @Override
    public ComponentType getType() {
        return null;
    }

    @Override
    public String toString() {
        return collect();
    }
}
