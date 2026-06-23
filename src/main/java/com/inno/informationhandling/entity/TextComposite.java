package com.inno.informationhandling.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;

public class TextComposite implements TextComponent {

    private final ComponentType type;
    private final List<TextComponent> components;

    public TextComposite(ComponentType type) {
        this.type = type;
        this.components = new ArrayList<>();
    }

    public void add(TextComponent component) {
        components.add(component);
    }

    @Override
    public String collect() {
        StringJoiner joiner = new StringJoiner(type.getDelimiter());
        for (TextComponent component : components) {
            joiner.add(component.collect());
        }
        return joiner.toString();
    }

    @Override
    public List<TextComponent> getComponents() {
        return Collections.unmodifiableList(components);
    }

    @Override
    public ComponentType getType() {
        return type;
    }

    @Override
    public String toString() {
        return collect();
    }
}
