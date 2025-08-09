package by.vitaliy.config;

import by.vitaliy.bookRepository.BookRepository;
import by.vitaliy.service.Service;
import com.google.inject.AbstractModule;
import com.google.inject.persist.jpa.JpaPersistModule;
import com.google.inject.persist.jpa.JpaPersistOptions;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        JpaPersistOptions options = JpaPersistOptions.builder().setAutoBeginWorkOnEntityManagerCreation(true).build();
        install(new JpaPersistModule("book-pu", options));
        bind(BookRepository.class);
        bind(Service.class);
    }
}
