package com.alura.literalura.main;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AuthorRepository;
import com.alura.literalura.repository.BookRepository;
import com.alura.literalura.service.ConvertData;
import com.alura.literalura.service.ExtractData;
import com.alura.literalura.service.RecommendationService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final RecommendationService recommendationService;

    private final Scanner scanner = new Scanner(System.in);
    private final ExtractData extractData = new ExtractData();
    private final ConvertData convert = new ConvertData();

    public Main(BookRepository bookRepository, AuthorRepository authorRepository, RecommendationService recommendationService) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.recommendationService = recommendationService;
    }

    public void showOptions() {

        while (true) {
            System.out.println("""

            *************** OPÇÕES *****************
            [1] Buscar livro pelo titulo
            [2] Listar livros registrados
            [3] Listar autores registrados
            [4] Listar autores vivos em um determinado ano
            [5] Listar livros em um determinado idioma
            [6] Listar os 10 livros mais baixados
            [7] Buscar livros por intervalo de anos
            [8] Buscar livros por gênero
            [9] Buscar livros por número de páginas
            [10] Buscar livros por formato
            [11] Buscar livros por nível de dificuldade
            [12] Buscar livros por tópico
            [13] Listar livros recentemente adicionados
            [14] Busca avançada
            [15] Encontrar livros similares
            [16] Top livros por gênero
            [0] Sair

            Escolha um opção:
            """);
            var option = scanner.nextLine();

            if (option.equalsIgnoreCase("0")) {
                System.out.println("""

                ***************************
                *** APLICAÇÃO ENCERRADA ***
                ***************************
                """);
                break;
            }

            switch (option) {
                case "1":
                    getData();
                    break;
                case "2":
                    getBooks();
                    break;
                case "3":
                    getAuthors();
                    break;
                case "4":
                    getAuthorByTimeline();
                    break;
                case "5":
                    getAuthorByLanguage();
                    break;
                case "6":
                    getTopDownloaded();
                    break;
                case "7":
                    getBooksByYearRange();
                    break;
                case "8":
                    getBooksByGenre();
                    break;
                case "9":
                    getBooksByPageCount();
                    break;
                case "10":
                    getBooksByFormat();
                    break;
                case "11":
                    getBooksByDifficulty();
                    break;
                case "12":
                    getBooksByTopic();
                    break;
                case "13":
                    getRecentlyAddedBooks();
                    break;
                case "14":
                    advancedSearch();
                    break;
                case "15":
                    getSimilarBooks();
                    break;
                case "16":
                    getTopBooksByGenre();
                    break;
                default:
                    System.out.println("""
                    **********************
                    *** OPÇÃO INVÁLIDA ***
                    **********************
                    """);

            }
        }
    }

    private void getData() {
        System.out.println("Informe o título do livro: ");
        var title = scanner.nextLine();

        var jsonResponse = extractData.getPageFrom(title);
        try {
            var json = convert.toObject(jsonResponse);

            // TODO: avoid exception if anyone book had been found (show a friendly message)
            BookData data = convert.getData(String.valueOf(json.get("results").get(0)), BookData.class);
            System.out.println("--------------------------------------");
            System.out.println("--------  RESULTADO DA BUSCA  --------");
            System.out.println("--------------------------------------");
            System.out.println("Titulo: " + data.title());
            data.author().forEach(a -> System.out.println("Autor: " + a.name()));
            System.out.println("Idioma: " + data.language().get(0));
            System.out.println("Numero de Downloads: " + data.download());
            System.out.println("--------------------------------------");

            saveData(data);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        } catch (DataIntegrityViolationException e) {
            System.out.println("""
            ************************************************
            *** O livro ja foi cadastrado anteriormente! ***
            ************************************************
            """);
        }

    }

    private void saveData(BookData data) {
        Optional<Author> storedAuthor = authorRepository.findByName(data.author().get(0).name());

        List<Book> bookCollection = new ArrayList<>();

        if (storedAuthor.isPresent()) {
            Book book = new Book();
            var author = storedAuthor.get();

            book.setTitle(data.title());
            book.setLanguage(data.language().stream().map(Language::new).collect(Collectors.toList()));
            book.setDownload(data.download());
            
            // Adicionar novos campos se disponíveis
            if (data.publicationYear() != null) {
                book.setPublicationYear(data.publicationYear());
            }
            
            if (data.genres() != null && !data.genres().isEmpty()) {
                book.setGenres(data.genres());
            }
            
            if (data.pageCount() != null) {
                book.setPageCount(data.pageCount());
            }
            
            if (data.formats() != null && !data.formats().isEmpty()) {
                book.setAvailableFormats(data.formats());
            }
            
            if (data.topics() != null && !data.topics().isEmpty()) {
                book.setTopics(data.topics());
            }
            
            if (data.readingDifficulty() != null) {
                book.setReadingDifficulty(data.readingDifficulty());
            }

            // create a book collection to set on author
            bookCollection.add(book);
            author.setBook(bookCollection);

            authorRepository.save(author);
        } else {

            Author author = new Author();
            for (AuthorData dAuthor : data.author()) {
                author.setName(dAuthor.name());
                author.setBirthYear(dAuthor.birthYear());
                author.setDeathYear(dAuthor.deathYear());
            }

            Book book = new Book(data.title(), author, data.language().stream().map(Language::new).collect(Collectors.toList()), data.download());
            
            // Adicionar novos campos se disponíveis
            if (data.publicationYear() != null) {
                book.setPublicationYear(data.publicationYear());
            }
            
            if (data.genres() != null && !data.genres().isEmpty()) {
                book.setGenres(data.genres());
            }
            
            if (data.pageCount() != null) {
                book.setPageCount(data.pageCount());
            }
            
            if (data.formats() != null && !data.formats().isEmpty()) {
                book.setAvailableFormats(data.formats());
            }
            
            if (data.topics() != null && !data.topics().isEmpty()) {
                book.setTopics(data.topics());
            }
            
            if (data.readingDifficulty() != null) {
                book.setReadingDifficulty(data.readingDifficulty());
            }
            
            bookRepository.save(book);
        }
    }

    private void getBooks() {
        List<Book> books = bookRepository.findAll();
        books.forEach(System.out::println);
    }

    private void getAuthors() {
        List<Author> authors = authorRepository.findAll();

        System.out.println("""
                ----------------------------
                --------- Autores ----------
                ----------------------------
                """);
        authors.forEach(System.out::println);
    }

    private void getAuthorByTimeline() {
        System.out.println("Insira o ano em que deseja pesquisar: ");
        var year = scanner.nextLine();

        List<Author> aliveAuthors = authorRepository.findAliveAuthors(year);

        System.out.println(
                """
                -------------------------------
                """ +
                "---- Autores vivos em " + year + " ----\n" +
                """
                -------------------------------
                """
        );
        aliveAuthors.forEach(System.out::println);
    }

    private void getAuthorByLanguage() {
        System.out.println("""
        -----------------------------------------
        --------------- IDIOMAS -----------------
        -----------------------------------------
        [ES] Espanhol
        [EN] Inglês
        [FR] Francês
        [PT] Português
        
        Insira o idioma para realizar a busca:
        """);
        String language = scanner.nextLine().toLowerCase();

//        List<Book> books = bookRepository.findByLanguageContainingIgnoreCase(language);
        List<Book> books = bookRepository.findByLanguage(language);
        System.out.println(
                """
                -----------------------
                """ +
                        "---- Livros em " + language.toUpperCase() + " ----\n" +
                        """
                        -----------------------
                        """
        );
        books.forEach(System.out::println);
    }

    private void getTopDownloaded() {
        List<Book> books = bookRepository.getTopDownloaded();
        System.out.println(
        """
        -----------------------------
        -- TOP 10 DOWNLOADED BOOKS --
        -----------------------------
        """
        );
        books.forEach(System.out::println);
    }

    private void getBooksByYearRange() {
        System.out.println("Insira o ano inicial: ");
        var startYear = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Insira o ano final: ");
        var endYear = Integer.parseInt(scanner.nextLine());
        
        List<Book> books = bookRepository.findByYearRange(startYear, endYear);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros publicados entre " + startYear + " e " + endYear + ":");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado neste intervalo de anos.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getBooksByGenre() {
        System.out.println("Insira o gênero literário: ");
        var genre = scanner.nextLine();
        
        List<Book> books = bookRepository.findByGenre(genre);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros do gênero '" + genre + "':");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado neste gênero.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getBooksByPageCount() {
        System.out.println("Insira o número mínimo de páginas: ");
        var minPages = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Insira o número máximo de páginas: ");
        var maxPages = Integer.parseInt(scanner.nextLine());
        
        List<Book> books = bookRepository.findByPageCountRange(minPages, maxPages);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros com " + minPages + " a " + maxPages + " páginas:");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado neste intervalo de páginas.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getBooksByFormat() {
        System.out.println("Insira o formato desejado (PDF, EPUB, TXT, etc.): ");
        var format = scanner.nextLine().toUpperCase();
        
        List<Book> books = bookRepository.findByFormat(format);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros disponíveis no formato '" + format + "':");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado neste formato.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getBooksByDifficulty() {
        System.out.println("Insira o nível de dificuldade de leitura (1-5): ");
        var level = Integer.parseInt(scanner.nextLine());
        
        if (level < 1 || level > 5) {
            System.out.println("Nível de dificuldade deve estar entre 1 e 5.");
            return;
        }
        
        List<Book> books = bookRepository.findByReadingDifficulty(level);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros com nível de dificuldade " + level + ":");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado com este nível de dificuldade.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getBooksByTopic() {
        System.out.println("Insira o tópico/assunto: ");
        var topic = scanner.nextLine();
        
        List<Book> books = bookRepository.findByTopic(topic);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros sobre o tópico '" + topic + "':");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado sobre este tópico.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getRecentlyAddedBooks() {
        System.out.println("Quantos livros deseja listar? ");
        var limit = Integer.parseInt(scanner.nextLine());
        
        List<Book> books = recommendationService.getRecentlyAdded(limit);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Livros adicionados recentemente:");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void advancedSearch() {
        System.out.println("Busca avançada (deixe em branco para ignorar o critério)");
        
        System.out.println("Título: ");
        var title = scanner.nextLine();
        title = title.isEmpty() ? null : title;
        
        System.out.println("Nome do autor: ");
        var authorName = scanner.nextLine();
        authorName = authorName.isEmpty() ? null : authorName;
        
        System.out.println("Idioma (abreviação): ");
        var language = scanner.nextLine();
        language = language.isEmpty() ? null : language;
        
        System.out.println("Ano mínimo de publicação: ");
        var minYearStr = scanner.nextLine();
        Integer minYear = minYearStr.isEmpty() ? null : Integer.parseInt(minYearStr);
        
        System.out.println("Ano máximo de publicação: ");
        var maxYearStr = scanner.nextLine();
        Integer maxYear = maxYearStr.isEmpty() ? null : Integer.parseInt(maxYearStr);
        
        System.out.println("Gênero: ");
        var genre = scanner.nextLine();
        genre = genre.isEmpty() ? null : genre;
        
        List<Book> books = bookRepository.advancedSearch(title, authorName, language, minYear, maxYear, genre);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Resultados da busca avançada:");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado com os critérios especificados.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    private void getSimilarBooks() {
        System.out.println("Insira o ID do livro: ");
        var bookId = Long.parseLong(scanner.nextLine());
        
        try {
            List<Book> similarBooks = recommendationService.findSimilarBooks(bookId);
            
            System.out.println("\n------------------------------------------");
            System.out.println("Livros similares recomendados:");
            System.out.println("------------------------------------------");
            
            if (similarBooks.isEmpty()) {
                System.out.println("Nenhum livro similar encontrado.");
            } else {
                similarBooks.forEach(System.out::println);
            }
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void getTopBooksByGenre() {
        System.out.println("Insira o gênero: ");
        var genre = scanner.nextLine();
        
        System.out.println("Quantos livros deseja listar? ");
        var limit = Integer.parseInt(scanner.nextLine());
        
        List<Book> books = recommendationService.getTopBooksByGenre(genre, limit);
        
        System.out.println("\n------------------------------------------");
        System.out.println("Top " + limit + " livros do gênero '" + genre + "':");
        System.out.println("------------------------------------------");
        
        if (books.isEmpty()) {
            System.out.println("Nenhum livro encontrado neste gênero.");
        } else {
            books.forEach(System.out::println);
        }
    }
}
