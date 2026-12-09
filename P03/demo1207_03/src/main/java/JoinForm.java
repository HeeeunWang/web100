import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

public class JoinForm {
    private String userId = "";
    private String password = "";
    private String passwordConfirm = "";
    private String name = "";
    private String age = "";
    private String email = "";
    private List<String> hobbies = List.of();
    private boolean agree;

    public static JoinForm from(HttpServletRequest request){
        JoinForm f = new JoinForm();
        f.userId = trim(request.getParameter("userId"));
        f.password = nvl(request.getParameter("password"));
        f.passwordConfirm = nvl(request.getParameter("passwordConfirm"));
        f.name = trim(request.getParameter("name"));
        f.age = trim(request.getParameter("age"));
        f.email = trim(request.getParameter("email"));
        String[] h = request.getParameterValues("hobby");
        f.hobbies = h == null ? List.of() : List.of(h);
        f.agree = "yes".equals(request.getParameter("agree"));
        return f;
    }

    public Map<String, String> validate(){
        Map<String, String> errors = new LinkedHashMap<>();
        if (!userId.matches("[a-z0-9]{4,12}")){
            errors.put("userId", "아이디는 영문 소문자와 숫자 4~12자리 입니다.");
        }
        if(password.length()<8){
            errors.put("password", "비밀번호는 8자 이상입니다.");
        }
        if(!password.equals(passwordConfirm)){
            errors.put("passwordConfirm", "비밀번호 확인이 일치하지 않습니다.");
        }
        if(name.isEmpty()||name.length()>30){
            errors.put("name", "이름은 1~30자로 입력하세요.");
        }
        if(!age.isEmpty()){
            try{
                int n = Integer.parseInt(age);
                if (n<14||n>120){
                    errors.put("age", "나이는 14~120 사이로 입력하세요.");
                }
            }catch(NumberFormatException e){
                errors.put("age", "나이는 숫자로 입력하세요.");
            }
        }
        if(!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")){
            errors.put("email", "이메일 형식이 올바르지 않습니다.");
        }
        if(!agree){
            errors.put("agree", "약관에 동의해야 가입할 수 있습니다.");
        }
        return errors;
    }

    private static String trim(String s) {
        return s == null ? "": s.trim();
    }

    private static String nvl(String s){
        return s == null ? "": s;
    }

    public String getUserId(){ return userId; }
    public String getName() { return name; }
    public String getAge() { return age; }
    public String getEmail() { return email; }
    public List<String> getHobbies() { return hobbies; }
    public boolean isAgree() { return agree; }
}
