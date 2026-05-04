package com.re.bookapp.repository;

import com.re.bookapp.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public BookRepository() {
        Book sample = new Book(idCounter.getAndIncrement(), "Đắc Nhân Tâm", "Dale Carnegie", "Khoa học", 1936, 320, "First News");
        books.add(sample);
    }

    public List<Book> findAll() {
        return books;
    }

    public Book findById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
    }

    public void update(Book book) {
        Book existing = findById(book.getId());
        if (existing != null) {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setGenre(book.getGenre());
            existing.setYear(book.getYear());
            existing.setPages(book.getPages());
            existing.setPublisher(book.getPublisher());
        }
    }

    public void deleteById(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    public List<Book> search(String keyword) {
        String lower = keyword.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lower)
                        || b.getAuthor().toLowerCase().contains(lower))
                .toList();
    }
}
