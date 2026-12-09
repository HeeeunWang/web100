import java.util.Map;

public class UserStore {
    private static final Map<String, String[]> USERS = Map.of(
    "kim", new String[]{"pass1234", "김철수"},
    "lee", new String[]{"lee12345", "이영희"});

    private UserStore() {
    }
    
    public static LoginUser authenticate(String id, String password) {
        String[] u = id == null ? null : USERS.get(id);
        if (u == null || !u[0].equals(password)) {
        return null;
        }
        return new LoginUser(id, u[1]);
    }
}
