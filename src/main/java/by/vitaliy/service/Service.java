package by.vitaliy.service;

import by.vitaliy.bookRepository.BookRepository;
import by.vitaliy.model.Author;
import by.vitaliy.model.Book;
import by.vitaliy.model.BookDetails;
import by.vitaliy.model.Review;
import com.google.common.base.Objects;
import com.google.inject.persist.Transactional;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Service {
    private final BookRepository bookRepository;

    @Inject
    public Service(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

//    public Optional<Book> findById(Long id) {
//        return bookRepository.findById(id);
//    }

//    @Transactional
//    public Book save(Book book) {
//        return bookRepository.save(book);
//    }
//
//    @Transactional
//    public Optional<Book> update(Long id, String newTitle) {
//        Optional<Book> bookOptional = bookRepository.findById(id);
//        if (bookOptional.isPresent()) {
//            Book book = bookOptional.get();
//            book.setTitle(newTitle);
//            Book saveBook = bookRepository.save(book);
//            return Optional.ofNullable(saveBook);
//        }
//        return Optional.empty();
//    }


    public List<Book> findByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    @Transactional
    public Book saveWithDetails(Book book, BookDetails bookDetails, List<Review> reviews, Set<Author> authors) {
        return bookRepository.saveWithDetails(book, bookDetails, reviews, authors);
    }

    public Optional<Book> findBookWithDetails(Long bookId) {
        return bookRepository.findBookWithDetails(bookId);
    }

    @Transactional
    public void updateBookDetails(Long id, String newIsbn) {
        bookRepository.updateBookDetails(id, newIsbn);
    }

    public List<Book> findBookByTitle(String title) {
        return bookRepository.findBookByTitle(title);
    }

    public List<Book> findBooksByAuthor(String authorName) {
        return bookRepository.findBooksByAuthor(authorName);
    }

    public List<Book> findBooksByYear(int year) {
        return bookRepository.findBooksByYear(year);
    }

    public List<Book> findBooksByIsbn(String isbn) {
        return bookRepository.findBooksByIsbn(isbn);
    }

    public List<Review> findReviewsByBook(int id){
        return bookRepository.findReviewsByBook(id);
    }

//    public List<Objects[]>findByRating(int rating){
//        return bookRepository.findByRating(rating);
//    }

    public List<Author> findAuthorByBooks(int idBook){
        return bookRepository.findAuthorByBooks(idBook);
    }

    public long countReviewsByBookId(int bookId) {
        return bookRepository.countReviewsByBookId(bookId);
    }

    public List<Book> findBooksWhereNotReview(){
        return bookRepository.findBooksWhereNotReview();
    }

    public  List<Book>FindBooksTopFiveByYear(){
        return bookRepository.FindBooksTopFiveByYear();
    }

}
