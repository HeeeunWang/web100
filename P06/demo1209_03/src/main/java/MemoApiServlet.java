import java.io.IOException;
import java.util.StringJoiner;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/api/memos/*")
public class MemoApiServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        StringJoiner arr = new StringJoiner(",", "[", "]"); // 구분자, 접두사, 접미사
        for (Memo m: store().list()){
            arr.add(m.toJson());
        }
        send(response, HttpServletResponse.SC_OK, arr.toString());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String text = request.getParameter("text");
        if(text==null||text.isBlank()||text.length()>100){
            send(response, HttpServletResponse.SC_BAD_REQUEST, "{\"error\":" + Json.quote("메모는 1~100자로 입력하세요.") + "}");
            return;
        }

        Memo m = store().add(text.trim());
        response.setHeader("Location", request.getContextPath() + "/api/memos/" + m.getId());
        send(response, HttpServletResponse.SC_CREATED, m.toJson());
        
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String path = request.getPathInfo();
        int id;
        try{
            id = Integer.parseInt(path==null? "": path.substring(1));
        }catch(NumberFormatException e){
            send(response, HttpServletResponse.SC_BAD_REQUEST,  "{\"error\":" + Json.quote("메모 번호가 필요합니다.") + "}");
            return;
        }
         if (!store().remove(id)) {
            send(response, HttpServletResponse.SC_NOT_FOUND, "{\"error\":" + Json.quote(id + "번 메모가 없습니다.") + "}");
            return;
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    private MemoStore store(){
        return (MemoStore) getServletContext().getAttribute("memoStore");
    }

    private void send(HttpServletResponse response, int status, String json) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().print(json);
    }
}
