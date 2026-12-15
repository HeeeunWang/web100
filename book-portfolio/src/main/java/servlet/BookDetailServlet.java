package servlet;

import java.io.IOException;

import books.Book;
import books.BookStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/books/detail"})
public class BookDetailServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        String id = request.getParameter("id");
        int bookId;
        // 쿼리파라미어 id 체크 -> null이면 session errMsg로 경고문 담아서 리디렉트
        if (id == null || id.isBlank()){
            request.getSession().setAttribute("errMsg", "도서번호(id)를 입력해주세요.");
            response.sendRedirect(request.getContextPath()+"/books"); // rederect로 넘기면 새로운 요청 발생!
            return;
        } else{
            // 쿼리파라미어 id 정수 파싱 -> 정수가 아니면 session errMsg로 경고문 담아서 리디렉트
            try {
                bookId = Integer.parseInt(id);
            } catch (NumberFormatException e) {
                request.getSession().setAttribute("errMsg", "올바른 도서번호(id)가 아닙니다.");
                response.sendRedirect(request.getContextPath()+"/books");
                return;
            }
            // 등록된 id 찾기
            for (Book book: store().list()){
                // 일치하는 id를 찾으면 request의 book에 담아서 bookDetail.jsp로 포워드
                if(book.getBookId()==bookId){
                    request.setAttribute("book", book);
                    request.getRequestDispatcher("/WEB-INF/views/board/bookDetail.jsp").forward(request, response);
                    return;
                }
            }
            // 등록된 id가 없으면 -> request의 book에 null을 담아서 bookDetail.jsp로 포워드
            // jsp에서 null일 경우 <c:if test="${empty book}">로 분기해서 등록되지 않은 id라고 표출
            request.setAttribute("id", id);
            request.setAttribute("book", null);
            request.getRequestDispatcher("/WEB-INF/views/board/bookDetail.jsp").forward(request, response);
        }
    }

    // context의 bookstore객체 참조
    private BookStore store(){
        return (BookStore) getServletContext().getAttribute("bookStore");
    }
}
