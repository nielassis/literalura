package com.alura.literalura.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String title;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Author author;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "book_languages",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id")
    )
    private List<Language> language;
    
    private Integer download;
    
    @Column(name = "publication_year")
    private Integer publicationYear;
    
    @ElementCollection
    @CollectionTable(name = "book_genres", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "genre")
    private List<String> genres = new ArrayList<>();
    
    @Column(name = "page_count")
    private Integer pageCount;
    
    @ElementCollection
    @CollectionTable(name = "book_formats", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "format")
    private List<String> availableFormats = new ArrayList<>();
    
    @ElementCollection
    @CollectionTable(name = "book_topics", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "topic")
    private List<String> topics = new ArrayList<>();
    
    @Column(name = "reading_difficulty")
    private Integer readingDifficulty; // 1-5 escala
    
    @Column(name = "added_date")
    private LocalDateTime addedDate;

    public List<Language> getLanguage() {
        return language;
    }

    public void setLanguage(List<Language> language) {
        this.language = language;
    }

    public Book() {
        this.addedDate = LocalDateTime.now();
    }

    public Book(String title, Author author, List<Language> language, Integer download) {
        this.title = title;
        this.author = author;
        this.language = language;
        this.download = download;
        this.addedDate = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getDownload() {
        return download;
    }

    public void setDownload(Integer download) {
        this.download = download;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }
    
    public void addGenre(String genre) {
        if (this.genres == null) {
            this.genres = new ArrayList<>();
        }
        this.genres.add(genre);
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public List<String> getAvailableFormats() {
        return availableFormats;
    }

    public void setAvailableFormats(List<String> availableFormats) {
        this.availableFormats = availableFormats;
    }
    
    public void addFormat(String format) {
        if (this.availableFormats == null) {
            this.availableFormats = new ArrayList<>();
        }
        this.availableFormats.add(format);
    }

    public List<String> getTopics() {
        return topics;
    }

    public void setTopics(List<String> topics) {
        this.topics = topics;
    }
    
    public void addTopic(String topic) {
        if (this.topics == null) {
            this.topics = new ArrayList<>();
        }
        this.topics.add(topic);
    }

    public Integer getReadingDifficulty() {
        return readingDifficulty;
    }

    public void setReadingDifficulty(Integer readingDifficulty) {
        this.readingDifficulty = readingDifficulty;
    }

    public LocalDateTime getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(LocalDateTime addedDate) {
        this.addedDate = addedDate;
    }

    @Override
    public String toString() {
        return "-------- LIVRO -----------\n" +
                "Titulo: " + title + "\n" +
                "Autor: " + author.getName() + "\n" +
                "Idioma: " + language.stream().map(Language::getAbbreviation).toList() + "\n" +
                "Numero de Downloads: " + download + "\n" +
                (publicationYear != null ? "Ano de publicação: " + publicationYear + "\n" : "") +
                (!genres.isEmpty() ? "Gêneros: " + String.join(", ", genres) + "\n" : "") +
                (pageCount != null ? "Número de páginas: " + pageCount + "\n" : "") +
                (!availableFormats.isEmpty() ? "Formatos disponíveis: " + String.join(", ", availableFormats) + "\n" : "") +
                (readingDifficulty != null ? "Dificuldade de leitura: " + readingDifficulty + "/5\n" : "") +
                "--------------------------\n";
    }
}
