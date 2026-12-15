public class Memo {
    private final int id;
    private final String text;

    public Memo(int id, String text){
        this.id = id;
        this.text = text;
    }

    public int getId(){return this.id;}
    public String getText(){return this.text;}

    public String toJson(){
        return "{\"id\":" + id + ",\"text\":" + Json.quote(text) + "}";
    }
}
