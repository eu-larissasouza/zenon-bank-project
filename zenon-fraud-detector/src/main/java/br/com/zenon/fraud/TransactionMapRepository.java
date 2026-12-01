package br.com.zenon.fraud;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactionsByOrigin;

    public TransactionMapRepository(List<Transaction> transactions) {
        Map<String, Transaction> map = new LinkedHashMap<>(transactions.size());
        for (Transaction transaction : transactions) {
            map.put(transaction.origin().name(), transaction);
        }
        this.transactionsByOrigin = Map.copyOf(map);
    }

    @Override
    public Optional<Transaction> findByOriginName(String originName) {
        if (originName == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(transactionsByOrigin.get(originName));
    }
}