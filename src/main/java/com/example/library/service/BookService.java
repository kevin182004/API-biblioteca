package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Constructor con inyección de dependencias
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Obtener todos los libros
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Obtener un libro por ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Crear un nuevo libro
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Actualizar libro
    public Optional<Book> updateBook(Long id, Book bookDetails) {
        return bookRepository.findById(id).map(book -> {
            book.setTitulo(bookDetails.getTitulo());
            book.setAutor(bookDetails.getAutor());
            return bookRepository.save(book);
        });
    }

    // Eliminar libro
    public boolean deleteBook(Long id) {
        return bookRepository.findById(id).map(book -> {
            bookRepository.delete(book);
            return true;
        }).orElse(false);
    }
}
