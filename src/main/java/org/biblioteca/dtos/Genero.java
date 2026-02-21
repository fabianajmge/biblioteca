package org.biblioteca.dtos;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum Genero {
    TERROR, FICCAO, ROMANCE, AVENTURA;

    public static Arrays getValues() {
        return (Arrays) Arrays.stream(Genero.values()).collect(Collectors.toList());
    }
}
