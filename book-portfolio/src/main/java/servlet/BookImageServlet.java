package servlet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import books.BookStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/books/image")
public class BookImageServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        // "/books/image?name=?"로 쿼리 파라미터 name 받아야함
        String name = request.getParameter("name"); // UUID 형식
        if (name == null || name.isBlank() || !name.matches("[0-9a-f\\-]{36}\\.(png|jpg|jpeg)")){
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path savedPath = Path.of(getServletContext().getInitParameter("uploadDir")).resolve(name);
        if (!Files.isRegularFile(savedPath)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setContentType(name.endsWith(".png") ? "image/png" : "image/jpeg");
        Files.copy(savedPath, response.getOutputStream());
    }

    // context의 bookstore객체 참조
    private BookStore store(){
        return (BookStore) getServletContext().getAttribute("bookStore");
    }
}
