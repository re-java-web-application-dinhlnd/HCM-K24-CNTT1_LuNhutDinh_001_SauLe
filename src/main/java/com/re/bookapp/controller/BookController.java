package com.re.bookapp.controller;

import com.re.bookapp.model.Book;
import com.re.bookapp.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("books")
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @ModelAttribute("genres")
    public List<String> genres() {
        return bookService.getGenres();
    }

    @GetMapping
    public String showBooksPage(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Book> books;
        if (keyword != null && !keyword.trim().isEmpty()) {
            books = bookService.searchBooks(keyword.trim());
        } else {
            books = bookService.getBooks();
        }
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "book/list";
    }

    @GetMapping("/add")
    public String showAddPage(Model model) {
        model.addAttribute("book", new Book());
        return "book/form";
    }

    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("book") Book book, BindingResult result, Model model) {
        validateYear(book, result);
        validateGenre(book, result);
        if (result.hasErrors()) {
            return "book/form";
        }
        bookService.addBook(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditPage(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id);
        if (book == null) {
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        return "book/form";
    }

    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable("id") Long id, @Valid @ModelAttribute("book") Book book, BindingResult result, Model model) {
        book.setId(id);
        validateYear(book, result);
        validateGenre(book, result);
        if (result.hasErrors()) {
            return "book/form";
        }
        bookService.updateBook(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    private void validateYear(Book book, BindingResult result) {
        if (book.getYear() != null && book.getYear() > LocalDate.now().getYear()) {
            result.rejectValue("year", "year.future", "Năm xuất bản không được lớn hơn năm hiện tại (" + LocalDate.now().getYear() + ")");
        }
    }

    private void validateGenre(Book book, BindingResult result) {
        if (book.getGenre() != null && !book.getGenre().isBlank() && !bookService.getGenres().contains(book.getGenre())) {
            result.rejectValue("genre", "genre.invalid", "Thể loại không hợp lệ");
        }
    }
}
