import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet (urlPatterns = {"/order", "/order-noprg"})
public class OrderServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String action = request.getContextPath() + request.getServletPath();
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>주문</title></head><body>");
        out.println("<h1>주문하기 (" + request.getServletPath() + ")</h1>");
        out.println("<form action=\"" + action + "\" method=\"post\">");
        out.println("<p>상품 <select name=\"item\"><option>키보드</option><option>마우스</option></select>");
        out.println("수량 <input type=\"number\" name=\"qty\" value=\"1\" min=\"1\" max=\"9\"></p>");
        out.println("<p><button type=\"submit\">주문</button></p></form>");
        out.println("<p>지금까지 주문 수: " + OrderStore.of(getServletContext()).count() + "</p>");
        out.println("</body></html>");
    }

    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        request.setCharacterEncoding("UTF-8");
        String item = request.getParameter("item");
        int qty = parseQty(request.getParameter("qty"));
        if(item==null || item.isBlank() || qty<1){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "상품과 수량을 확인하세요.");
            return;
        }
        OrderStore store = OrderStore.of(getServletContext());
        Order order = store.add(item, qty);

        if(request.getServletPath().equals("/order")){
            response.sendRedirect((request.getContextPath()+"/order/done?id="+order.getId()));
            return;
        }
        response.setContentType("text/html; charset=UTF-8");
        response.getWriter().println("<p>주문 완료 #" + order.getId() + " (전체 주문 수: " + store.count() + ")</p>");
    }

    private int parseQty(String s){
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
