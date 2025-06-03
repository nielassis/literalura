package com.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookData(
        String title,
        @JsonAlias("authors") List<AuthorData> author,
        @JsonAlias("languages") List<String> language,
        @JsonAlias("download_count") Integer download,
        Integer publicationYear,
        List<String> genres,
        Integer pageCount,
        List<String> formats,
        List<String> topics,
        Integer readingDifficulty
) {
}
