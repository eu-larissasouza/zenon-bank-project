package br.com.zenon;

import br.com.zenon.fraud.FraudAnalyzer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.io.TransactionIngestor;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        String fileName = "PS_20174392719_1491204439457_log.csv";

        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingest(fileName);

        FraudAnalyzer analyzer = new FraudAnalyzer(transactions);

        System.out.println("1. Total de Fraudes: " + analyzer.countFrauds());

        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        analyzer.top3FraudsByAmount()
                .forEach(amount -> System.out.println(amount.toPlainString()));

        System.out.println("3. Clientes Suspeitos:");
        analyzer.top5SuspectCustomers()
                .forEach(System.out::println);

        System.out.println("4. Prejuizo Total: " + analyzer.totalLossCauseByFrauds().toPlainString());

        System.out.println("5. Fraudes por Tipo:");
        analyzer.fraudsByType()
                .forEach((type, count) -> System.out.println("- " + type + ": " + count));
    }
}