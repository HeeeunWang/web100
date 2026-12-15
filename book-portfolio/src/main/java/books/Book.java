package books;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private Integer price;
    private String description;
    private String originFilename;
    private String savedFilename;
    private LocalDateTime createdAt;

    public Book(int bookId, String title, String author, String publisher, Integer price, 
        String description, String originFilename, String savedFilename, LocalDateTime createdAt){
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.publisher = publisher;
            this.price = price;
            this.description = description;
            this.originFilename = originFilename;
            this.savedFilename = savedFilename;
            this.createdAt = createdAt;
    }

    // bookId getter & setter
    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    // title getter & setter
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    // author getter & setter
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    // publisher getter & setter
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    // price getter & setter
    public Integer getPrice() {
        return price;
    }
    public void setPrice(Integer price) {
        this.price = price;
    }
    // description getter & setter
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    // originFilename getter & setter
    public String getOriginFilename() {
        return originFilename;
    }
    public void setOriginFilename(String originFilename) {
        this.originFilename = originFilename;
    }
    // savedFilename getter & setter
    public String getSavedFilename() {
        return savedFilename;
    }
    public void setSavedFilename(String savedFilename) {
        this.savedFilename = savedFilename;
    }
    // createdAt getter & setter
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public String getStringCreatedAt(){
        return createdAt.format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }
}
