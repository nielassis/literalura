package com.alura.literalura.service;

import com.alura.literalura.model.Book;
import com.alura.literalura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    
    private final BookRepository bookRepository;
    
    @Autowired
    public RecommendationService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    public List<Book> findSimilarBooks(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));
        
        // Encontrar livros do mesmo autor
        List<Book> byAuthor = bookRepository.findByAuthor(book.getAuthor());
        byAuthor.removeIf(b -> b.getId().equals(bookId)); // Remover o livro atual
        
        // Encontrar livros dos mesmos gêneros
        Set<Book> byGenres = new HashSet<>();
        if (book.getGenres() != null && !book.getGenres().isEmpty()) {
            for (String genre : book.getGenres()) {
                List<Book> genreBooks = bookRepository.findByGenre(genre);
                byGenres.addAll(genreBooks);
            }
            byGenres.removeIf(b -> b.getId().equals(bookId)); // Remover o livro atual
        }
        
        // Combinar e ordenar por relevância
        Map<Book, Integer> relevanceScore = new HashMap<>();
        
        // Livros do mesmo autor têm peso 3
        for (Book authorBook : byAuthor) {
            relevanceScore.put(authorBook, 3);
        }
        
        // Livros do mesmo gênero têm peso 1, somando para cada gênero em comum
        for (Book genreBook : byGenres) {
            int currentScore = relevanceScore.getOrDefault(genreBook, 0);
            
            // Contar gêneros em comum
            int commonGenres = 0;
            if (book.getGenres() != null && genreBook.getGenres() != null) {
                for (String genre : book.getGenres()) {
                    if (genreBook.getGenres().contains(genre)) {
                        commonGenres++;
                    }
                }
            }
            
            relevanceScore.put(genreBook, currentScore + commonGenres);
        }
        
        // Ordenar por pontuação de relevância (maior para menor)
        return relevanceScore.entrySet().stream()
                .sorted(Map.Entry.<Book, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .limit(5) // Limitar a 5 recomendações
                .collect(Collectors.toList());
    }
    
    public List<Book> getTopBooksByGenre(String genre, int limit) {
        List<Book> genreBooks = bookRepository.findByGenre(genre);
        return genreBooks.stream()
                .sorted(Comparator.comparing(Book::getDownload).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
    
    public List<Book> getRecentlyAdded(int limit) {
        return bookRepository.findRecentlyAdded(org.springframework.data.domain.PageRequest.of(0, limit));
    }
} 