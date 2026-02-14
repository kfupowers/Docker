package ru.kpfu.itis.shakirov.entity;

public class Book {
    private Integer id;
    private String name;
    private String author;
    private String description;
    private String photoPath;
    private Integer bookCount;
    private Boolean published;

    public Book() {}

    public Book(String name, String author, String description, String photoPath, Integer bookCount, Boolean published) {
        this.name = name;
        this.author = author;
        this.description = description;
        this.bookCount = bookCount;
        this.photoPath = photoPath;
        this.published = published;
    }

    public Book(Integer id, String name, String author, String description, String photoPath, Integer bookCount, Boolean published) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.description = description;
        this.bookCount = bookCount;
        this.photoPath = photoPath;
        this.published = published;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public Integer getBookCount() {
        return bookCount;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public Boolean getPublished() {
        return published;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public void setBookCount(Integer bookCount) {
        this.bookCount = bookCount;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }
}
