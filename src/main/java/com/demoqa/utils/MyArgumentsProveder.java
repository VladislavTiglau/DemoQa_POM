package com.demoqa.utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

import static org.junit.jupiter.params.provider.Arguments.arguments;

public class MyArgumentsProveder implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) throws Exception {
        return Stream.of(
                arguments("Robert Weide","weide@gm.com","Rerlin"),
                arguments("Robert1 Weide","weide@gm.com","Rerlin"),
                arguments("Robert2 Weide","weide@gm.com","Rerlin")
        );
    }
}
