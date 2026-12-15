package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servletUtil.Post;
import servletUtil.PostRepository;

@WebServlet(urlPatterns = {"/board/list", "/board/view"})
public class BoardServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        if(request.getServletPath().equals("/board/view")){
            Post post = null;
            try {
                post = PostRepository.findById(Integer.parseInt(request.getParameter("id")));
            } catch (NumberFormatException e) {
                post = null;
            }
            if (post == null){
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            request.setAttribute("post", post);
            request.getRequestDispatcher("/WEB-INF/views/board/view.jsp").forward(request, response);
            return;
        }
        String q = request.getParameter("q");
        request.setAttribute("post", PostRepository.findAll(q));
        request.getRequestDispatcher("/WEB-INF/views/board/list.jsp").forward(request, response);
    }
}
