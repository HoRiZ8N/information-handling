package com.inno.informationhandling.entity;

import java.util.List;

public interface TextComponent {

    String collect();

    List<TextComponent> getComponents();

    ComponentType getType();
}
