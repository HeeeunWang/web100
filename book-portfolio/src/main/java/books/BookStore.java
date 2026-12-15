package books;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class BookStore {
    private List<Book> books = new CopyOnWriteArrayList<>();
    private AtomicInteger id = new AtomicInteger();

    public BookStore(){
        add("도서명01", "저자01", "출판사01", 13500, "테스트 도서 01번", null, null);
        add("도서명02", "저자02", "출판사03", 18000, "테스트 도서 02번", null, null);
    }

    public List<Book> list(){
        return books;
    }

    public Book add(String title, String author, String publisher, int price, String description, String originFilename, String savedFilename){
        // Book 입력 변수
        // int bookId, String title, String author, String publisher, int price, String description, String originFilename, String savedFilename, LocalDateTime createdAt
        Book b = new Book(id.incrementAndGet(), title, author, publisher, price, description, originFilename, savedFilename, LocalDateTime.now());
        books.add(b);
        return b;
    }
}
