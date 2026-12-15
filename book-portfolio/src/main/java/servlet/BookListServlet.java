package servlet;

import java.io.IOException;

import books.BookStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/books"})
public class BookListServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.setAttribute("bookStore", store());
        request.getRequestDispatcher("/WEB-INF/views/board/bookList.jsp").forward(request, response);
        System.out.println("---------- from /books doGet Go to /WEB-INF/views/board/bookList.jsp ");
    }

    // context의 bookstore객체 참조
    private BookStore store(){
        return (BookStore) getServletContext().getAttribute("bookStore");
    }
}

