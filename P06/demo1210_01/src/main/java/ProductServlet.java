import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet{
    private static final List<Product> PRODUCT = List.of(
        new Product(1, "기계식 키보드", 89000, 12),
        new Product(2, "무선 마우스", 32000, 0),
        new Product(3, "27인치 모니터", 259000, 5),
        new Product(4, "USB 허브", 19000, 30)
    );

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        String q = request.getParameter("q");
        List<Product> result = new ArrayList<>();
        for (Product p: PRODUCT){
            if (q==null || q.isBlank() || p.getName().contains(q)){
                result.add(p);
            }
        }
        request.setAttribute("products", result);
        request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);
    }
}
