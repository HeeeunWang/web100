package servlet;

import java.io.IOException;

import books.BookStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/books/new"})
public class BookCreateServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        // post 방식은 getParameter 전에 문자열 인코딩이 필요함
        request.setCharacterEncoding("UTF-8");
        String createTitle = request.getParameter("createTitle");
        String createAuthor = request.getParameter("createAuthor");
        String createPublisher = request.getParameter("createPublisher");
        String createPrice = request.getParameter("createPrice");
        Integer createIntPrice = null;
        String createDescription = request.getParameter("createDescription");
        
        if(createTitle == null || createTitle.isBlank() || createAuthor == null || createAuthor.isBlank()){
            request.setAttribute("errMsg", "도서명과 저자를 입력해주세요");
            // request에 createTitle createAuthor createPublisher createPrice createDescription를 다시 담아야하는지?
            request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
            return;
        }
        if(createPrice != null && !createPrice.isBlank()){
            try {
                createIntPrice = Integer.parseInt(createPrice);
                if (createIntPrice<0){
                    request.setAttribute("errMsg", "가격은 0이상의 양수로 입력해주세요");
                    request.setAttribute("createPrice", "");
                    request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
                    return;
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errMsg", "가격은 정수로 입력해주세요");
                request.setAttribute("createPrice", "");
                request.getRequestDispatcher("/WEB-INF/views/board/bookForm.jsp").forward(request, response);
                return;
            }
        }
        store().add(createTitle.trim(), createAuthor.trim(), createPublisher == null ? "" : createPublisher.trim(), 
            createIntPrice, createDescription == null ? "" : createDescription.trim(), null, null);
        request.getSession().setAttribute("successMsg", "등록되었습니다.");
        response.sendRedirect(request.getContextPath()+"/books");
        // response.sendRedirect(request.getContextPath()+"/books/new"); < request를 초기화시켜서 폼으로 
    }

    // context의 bookstore객체 참조
    private BookStore store(){
        return (BookStore) getServletContext().getAttribute("bookStore");
    }
}
