package transactions;

import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private final List<Transaction> list = new ArrayList<>();

    public void add(Transaction tx) {
        list.add(tx);
    }

    public List<Transaction> all() {
        return new ArrayList<>(list);
    }
}
