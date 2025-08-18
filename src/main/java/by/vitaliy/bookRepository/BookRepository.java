package by.vitaliy.bookRepository;

import by.vitaliy.model.Author;
import by.vitaliy.model.Book;
import by.vitaliy.model.BookDetails;
import by.vitaliy.model.Review;
import com.google.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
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

    public List<Book> findBookWithDetailByIsbn(String isbn) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE b.bookDetails.isbn = :isbn ORDER BY b.bookDetails.publicationYear DESC", Book.class);
        query.setParameter("isbn", isbn);
        return query.getResultList();
    }

    public long countBooksAuthorYear(int year) {
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(b) FROM Book b WHERE b.bookDetails.publicationYear > :year", Long.class);
        query.setParameter("year", year);
        return query.getSingleResult();
    }

    public List<Review> findReviewsByBookId(Long bookId) {
        TypedQuery<Review> query = em.createQuery("SELECT r FROM Review r WHERE r.book.id = :bookID ", Review.class);
        query.setParameter("bookId", bookId);
        return query.getResultList();
    }

    public List<Author> findAuthorsByBookId(Long bookId) {
        TypedQuery<Author> query = em.createQuery("SELECT a FROM Author a JOIN a.book b WHERE b.id= :bookId", Author.class);
        query.setParameter("bookId", bookId);
        return query.getResultList();
    }


    //home work-------------------------------------------------------------------------------------------------------------------
    //1
    public List<Book> findBooksByAuthor(String authorName) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.authors a WHERE a.name = :authorName ORDER BY b.title", Book.class);
        query.setParameter("authorName", authorName);
        return query.getResultList();
    }

    //2
    public List<Book> findBooksByYear(int year) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.bookDetails y WHERE y.publicationYear = :year", Book.class);
        query.setParameter("year", year);
        return query.getResultList();
    }

    //3
    public List<Book> findBooksByIsbn(String isbn) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.bookDetails y WHERE LOWER(y.isbn) = :isbn", Book.class);
        query.setParameter("isbn", isbn);
        return query.getResultList();
    }

    //4
    public List<Review> findReviewsByBook(int id) {
        TypedQuery<Review> query = em.createQuery("FROM Review r WHERE r.book.id = :id ", Review.class);
        query.setParameter("id", id);
        return query.getResultList();
    }

    //5
//    public List<Objects[]> findByRating(int rat){
//        Query query = em.createQuery("SELECT t.text FROM Review r WHERE r.rating = :rat");
//
//    }

    //6
    public List<Book> findBookByTitle(String title) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(:title) ORDER BY b.title", Book.class);
        query.setParameter("title", "%" + title + "%");
        return query.getResultList();
    }

    //7
    public List<Author> findAuthorByBooks(int bookId) {
        TypedQuery<Author> query = em.createQuery("SELECT a FROM Author a JOIN a.books b WHERE b.id= :bookId", Author.class);
        query.setParameter("bookId", bookId);
        return query.getResultList();
    }

    //8
    public long countReviewsByBookId(int bookId) {
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(r) FROM Review r WHERE r.book.id = :bookId", Long.class);
        query.setParameter("bookId",bookId);
        return query.getSingleResult();
    }

    //9
    public List<Book> findBooksWhereNotReview(){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b LEFT JOIN b.reviews r WHERE r IS NULL ORDER BY b.title", Book.class);
        return query.getResultList();
    }

    //10
    public List<Book>FindBooksTopFiveByYear(){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.bookDetails d ORDER BY d.publicationYear DESC ", Book.class);
        return query.getResultList();
    }


}