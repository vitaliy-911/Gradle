package by.vitaliy;

import by.vitaliy.config.AppModule;
import by.vitaliy.model.Author;
import by.vitaliy.model.Book;
import by.vitaliy.model.BookDetails;
import by.vitaliy.model.Review;
import by.vitaliy.service.Service;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.persist.PersistService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;


public class BookApplication {

    private static final Logger logger = LogManager.getLogger(BookApplication.class);

    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new AppModule());
        PersistService persistService = injector.getInstance(PersistService.class);
        persistService.start();

        Service service = injector.getInstance(Service.class);
        try {
            Book book1 = new Book("Война и мир2");
            BookDetails bookDetails = new BookDetails("11978-5-123456_7", 1869);
            List<Review> reviews = Arrays.asList(new Review("supper", 5));
            Set<Author> authors = Set.of((new Author("Лев Толстой")));

            Book book = service.saveWithDetails(book1, bookDetails, reviews, authors);
            logger.info(book);


//            logger.info("Создана книга с id :{}", book1.getId());
//            Optional<Book> details = service.findBookWithDetails(1L);
//            List<Book> bookList = service.findAll();
//            bookList.forEach(logger::info);

//            service.update(1L, "Преступления без наказания")
//                    .ifPresent(b -> logger.info(book1 + " обновлен "));

//            logger.info("Ищем по назвению");
//
//            List<Book> byTitle = service.findByTitle("В");
//            logger.info(byTitle);


        } catch (Exception e) {
            logger.info("Ошибка сети");
        } finally {
            persistService.stop();
        }
    }
}
