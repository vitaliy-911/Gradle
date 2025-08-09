package by.vitaliy;

import by.vitaliy.config.AppModule;
import by.vitaliy.model.Book;
import by.vitaliy.service.Service;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.persist.PersistService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;


public class BookApplication {

    private static final Logger logger = LogManager.getLogger(BookApplication.class);

    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new AppModule());
        PersistService persistService = injector.getInstance(PersistService.class);
        persistService.start();

        Service service = injector.getInstance(Service.class);
        try {
            Book book = new Book("Толстой", "Война и мир");
            Book book1 = new Book("Достоевский", "Преступление и наказания");
            service.save(book);
            service.save(book1);
            logger.info("Книги сохранены в базу данных");

            List<Book> bookList = service.findAll();
            bookList.forEach(System.out::println);

            service.update(1L, "Преступления без наказания")
                    .ifPresent(b -> logger.info(book1 + " обновлен "));



        } catch (Exception e) {
            logger.info("Ошибка сети");
        }
        finally {
            persistService.stop();
        }
    }
}
