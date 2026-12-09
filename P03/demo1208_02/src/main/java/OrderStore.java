import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletContext;

public class OrderStore {
    private final List<Order> orders = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    public static synchronized OrderStore of (ServletContext ctx){
        OrderStore store = (OrderStore) ctx.getAttribute("orderStore");
        if(store==null){
            store= new OrderStore();
            ctx.setAttribute("orderStore", store);
        }
        return store;
    }

    public Order add(String item, int qty){
        Order o = new Order(seq.incrementAndGet(), item, qty);
        orders.add(o);
        return o;
    }

    public Order find(int id){
        for (Order o : orders){
            if(o.getId()==id){
                return o;
            }
        }
        return null;
    }

    public int count(){
        return orders.size();
    }
}
