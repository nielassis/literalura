package com.alura.literalura.repository;

import com.alura.literalura.model.Author;
import com.alura.literalura.model.Book;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
//    @Query("SELECT b FROM Book b WHERE b.language ILIKE %:language")
    @Query("SELECT b FROM Book b JOIN b.language l WHERE l.abbreviation ILIKE %:language")
    List<Book> findByLanguage(String language);

//    List<Book> findByLanguageContainingIgnoreCase(String language);

    @Query("SELECT b FROM Book b ORDER BY b.download DESC LIMIT 10")
    List<Book> getTopDownloaded();
    
    @Query("SELECT b FROM Book b WHERE b.publicationYear BETWEEN :startYear AND :endYear")
    List<Book> findByYearRange(Integer startYear, Integer endYear);
    
    @Query("SELECT b FROM Book b WHERE :genre MEMBER OF b.genres")
    List<Book> findByGenre(String genre);
    
    @Query("SELECT b FROM Book b WHERE b.download >= :minDownloads")
    List<Book> findByMinimumDownloads(Integer minDownloads);
    
    @Query("SELECT b FROM Book b WHERE b.pageCount BETWEEN :minPages AND :maxPages")
    List<Book> findByPageCountRange(Integer minPages, Integer maxPages);
    
    @Query("SELECT b FROM Book b WHERE :format MEMBER OF b.availableFormats")
    List<Book> findByFormat(String format);
    
    @Query("SELECT b FROM Book b WHERE b.readingDifficulty = :level")
    List<Book> findByReadingDifficulty(Integer level);
    
    @Query("SELECT b FROM Book b WHERE :topic MEMBER OF b.topics")
    List<Book> findByTopic(String topic);
    
    @Query("SELECT b FROM Book b ORDER BY b.addedDate DESC")
    List<Book> findRecentlyAdded(Pageable pageable);
    
    List<Book> findByAuthor(Author author);
    
    // Busca combinada com critérios múltiplos
    @Query("SELECT b FROM Book b WHERE " +
           "(:title IS NULL OR b.title LIKE %:title%) AND " +
           "(:authorName IS NULL OR b.author.name LIKE %:authorName%) AND " +
           "(:language IS NULL OR EXISTS (SELECT l FROM b.language l WHERE l.abbreviation = :language)) AND " +
           "(:minYear IS NULL OR b.publicationYear >= :minYear) AND " +
           "(:maxYear IS NULL OR b.publicationYear <= :maxYear) AND " +
           "(:genre IS NULL OR :genre MEMBER OF b.genres)")
    List<Book> advancedSearch(
        @Param("title") String title,
        @Param("authorName") String authorName,
        @Param("language") String language,
        @Param("minYear") Integer minYear,
        @Param("maxYear") Integer maxYear,
        @Param("genre") String genre
    );
}
