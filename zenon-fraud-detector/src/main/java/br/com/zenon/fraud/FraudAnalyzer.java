package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    List<Transaction> transactionsList;

    public FraudAnalyzer(List<Transaction> transactionsList) {
        this.transactionsList = transactionsList;
    }

    public long countFrauds() {
        return transactionsList.stream().filter(Transaction::isFraud).count();
    }

    public List<BigDecimal> top3FraudsByAmount() {
        return transactionsList.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(3)
                .map(Transaction::amount)
                .toList();
    }

    public List<String> top5SuspectCustomers() {
        return transactionsList.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(t -> t.origin().name())
                .distinct()
                .limit(5)
                .toList();
    }


    public BigDecimal totalLossCauseByFrauds() {
        return transactionsList.stream().filter(Transaction::isFraud).map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<Transaction.Type, Long> fraudsByType() {
        return transactionsList.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }

}
