package com.re.bookapp.model;

import jakarta.validation.constraints.*;

public class Book {
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 200, message = "Tiêu đề phải từ 5 đến 200 ký tự")
    private String title;

    @NotBlank(message = "Tác giả không được để trống")
    @Size(min = 3, max = 100, message = "Tác giả phải từ 3 đến 100 ký tự")
    private String author;

    @NotBlank(message = "Thể loại không được để trống")
    private String genre;

    @NotNull(message = "Năm xuất bản không được để trống")
    @Min(value = 1900, message = "Năm xuất bản phải từ 1900")
    private Integer year;

    @NotNull(message = "Số trang không được để trống")
    @Min(value = 20, message = "Số trang phải từ 20")
    @Max(value = 2000, message = "Số trang tối đa 2000")
    private Integer pages;

    @Size(max = 100, message = "Nhà xuất bản tối đa 100 ký tự")
    private String publisher;

    public Book() {
    }

    public Book(Long id, String title, String author, String genre, Integer year, Integer pages, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.pages = pages;
        this.publisher = publisher;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
