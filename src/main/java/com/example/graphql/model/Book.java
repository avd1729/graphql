package com.example.graphql.model;

import java.util.Arrays;
import java.util.List;

public record Book(Integer id, String name, Integer pageCount) {
    public static List<Book> books = Arrays.asList(
            new Book(1, "Psychology of Money", 300),
            new Book(2, "Rich dad, Poor dad", 400)
    );
}
