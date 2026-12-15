import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoStore {
    private final List<Memo> memos = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger();

    public MemoStore(){
        add("첫 메모");
        add("Json으로 주고받기");
    }

    public List<Memo> list(){
        return memos;
    }

    public Memo add(String text){
        Memo m = new Memo(seq.incrementAndGet(), text);
        memos.add(m);
        return m;
    }

    public boolean remove(int id){
        return memos.removeIf(m -> m.getId()==id);
    }
}
