import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/join")
public class JoinServlet extends HttpServlet{
    // 상수
    private static final String[][] HOBBIES = {{"game", "게임"}, {"book", "독서"}, {"music", "음악"}, {"sport", "운동"}};

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        render(response, new JoinForm(), Map.of());
    }

    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        request.setCharacterEncoding("ETF-8");
        JoinForm form = JoinForm.from(request);
        Map<String, String> errors = form.validate();
        if(!errors.isEmpty()){
            render(response, form, errors);
            return;
        }
        response.setContentType("text/html; chatset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>가입 완료</title></head><body>");
        out.println("<h1>가입을 환영합니다</h1>");
        out.println("<p>아이디: " + Html.escape(form.getUserId()) + "</p>");
        out.println("<p>이름: " + Html.escape(form.getName()) + "</p>");
        out.println("<p>이메일: " + Html.escape(form.getEmail()) + "</p>");
        out.println("<p>취미: " + Html.escape(String.join(", ", form.getHobbies())) + "</p>");
        out.println("</body></html>");
    }

    private void render(HttpServletResponse response, JoinForm f, Map<String, String> errors) throws IOException{
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>회원가입<\title>");
        out.println("<style>.err{color:#c0392b;font-size:0.9em} label{display:inline-block;width:110px}</style></head><body>");
        out.println("<h1>회원가입</h1>");
        if (!errors.isEmpty()) {
            out.println("<p class=\"err\">입력값을 확인하세요. (" + errors.size() + "건)</p>");
        }
        out.println("<form action=\"join\" method=\"post\">");
        field(out, "userId", "아이디", "text", f.getUserId(), errors);
        field(out, "password", "비밀번호", "password", "", errors);
        field(out, "passwordConfirm", "비밀번호 확인", "password", "", errors);
        field(out, "name", "이름", "text", f.getName(), errors);
        field(out, "age", "나이(선택)", "text", f.getAge(), errors);
        field(out, "email", "이메일", "text", f.getEmail(), errors);
        StringBuilder hb = new StringBuilder("<p><label>취미</label>");
        for (String[] h : HOBBIES) {
            String checked = f.getHobbies().contains(h[0]) ? " checked" : "";
            hb.append("<input type=\"checkbox\" name=\"hobby\" value=\"").append(h[0]).append("\"").append(checked).append(">").append(h[1]).append(" ");
        }
        out.println(hb.append("</p>"));
        out.println("<p><input type=\"checkbox\" name=\"agree\" value=\"yes\"" + (f.isAgree() ? " checked" : "") + "> 약관에 동의합니다 " + err(errors, "agree") + "</p>");
        out.println("<p><button type=\"submit\">가입</button></p>");
        out.println("</form></body></html>");
    }

    private void field(PrintWriter out, String name, String label, String type, String value, Map<String, String> errors){
        out.println("<p><label for=\"" + name + "\">" + label + "</label>"
        + "<input type=\"" + type + "\" id=\"" + name + "\" name=\"" + name + "\" value=\"" + Html.escape(value) + "\"> " + err(errors, name) + "</p>");
    }

    private String err(Map<String, String> errors, String name){
        String msg = errors.get(name);
        return msg == null ? "" : "<span class=\"err\">" + Html.escape(msg) + "</span>";
    }
    
}
