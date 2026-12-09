import java.io.Serializable;

public class LoginUser implements Serializable {
    private static final long seriaVersionUID = 1L;

    private final String id;
    private final String name;

    public LoginUser(String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    
    @Override
    public String toString() {
        return name + "(" + id + ")";
    }
}
