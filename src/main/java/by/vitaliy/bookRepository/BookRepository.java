package by.vitaliy.bookRepository;

import by.vitaliy.model.Author;
import by.vitaliy.model.Book;
import by.vitaliy.model.BookDetails;
import by.vitaliy.model.Review;
import com.google.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class BookRepository {

    private final EntityManager em;

    @Inject
    public BookRepository(EntityManager em) {
        this.em = em;

    }

    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
    }

    public Optional<Book> findById(Long id) {
        Book book = em.find(Book.class, id);
        return Optional.ofNullable(book);
    }


//    public Book save(Book book) {
//        Book bookResult;
//        if (book.getId() == null) {
//            em.persist(book);
//            bookResult = book;
//        } else {
//            bookResult = em.merge(book);
//        }
//        return bookResult;
//    }


    public List<Book> findByTitle(String title) {
        return em.createQuery("SELECT b FROM Book b WHERE b.title LIKE :title", Book.class)
                .setParameter("title", "%" + title + "%")
                .getResultList();

    }

    public List<Book> findByAuthor(String author) {
        return em.createNamedQuery("Book.findByAuthor", Book.class)
                .setParameter("author", author)
                .getResultList();
    }

    public Book saveWithDetails(Book book, BookDetails bookDetails, List<Review> reviews, Set<Author> authors) {
        book.setBookDetails(bookDetails);
        book.setReviews(reviews);
        book.setAuthors(authors);

        reviews.forEach(review -> review.setBook(book));
        authors.forEach(author -> author.getBooks().add(book));

        // bookDetails.setBook(book);
        return em.merge(book);
    }

    public Optional<Book> findBookWithDetails(Long bookId) {
        Book book = em.find(Book.class, bookId);
        return Optional.ofNullable(book);
    }

    public void updateBookDetails(Long id, String newIsbn) {
        Book book = em.find(Book.class, id);
        if (book != null && book.getBookDetails() != null) {
            book.getBookDetails().setIsbn(newIsbn);
            em.merge(book);
        }
    }


}
