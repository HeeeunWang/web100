public class Order {
    private final int id;
    private final String item;
    private final int qty;

    public Order(int id, String item, int qty){
        this.id = id;
        this.item = item;
        this.qty = qty;
    }

    public int getId(){return this.id;}
    public String getItem(){return this.item;}
    public int getQty(){return this.qty;}
}
