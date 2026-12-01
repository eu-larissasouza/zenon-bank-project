package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionListRepository;
import br.com.zenon.fraud.TransactionMapRepository;
import br.com.zenon.fraud.TransactionRepository;
import br.com.zenon.fraud.io.TransactionIngestor;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) throws IOException {
        String fileName = "PS_20174392719_1491204439457_log.csv";

        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingest(fileName);
        System.out.println("Total de transações carregadas: " + transactions.size());

        TransactionRepository listRepository = new TransactionListRepository(transactions);
        TransactionRepository mapRepository = new TransactionMapRepository(transactions);

        // Testes básicos de busca
        printSearchResult("C12345", listRepository.findByOriginName("C12345"));
        printSearchResult("C1231006815", listRepository.findByOriginName("C1231006815"));

        // Pior caso: último cliente carregado na lista (ou C1868032458 caso esteja lá)
        String worstCaseOrigin = transactions.isEmpty()
                ? "C1868032458"
                : transactions.get(transactions.size() - 1).origin().name();

        long startList = System.nanoTime();
        Optional<Transaction> foundInList = listRepository.findByOriginName(worstCaseOrigin);
        long elapsedList = System.nanoTime() - startList;

        long startMap = System.nanoTime();
        Optional<Transaction> foundInMap = mapRepository.findByOriginName(worstCaseOrigin);
        long elapsedMap = System.nanoTime() - startMap;

        System.out.println("\n--- Benchmark pior caso (" + worstCaseOrigin + ") ---");
        System.out.println("ListRepository -> encontrado: " + foundInList.isPresent()
                + " | " + elapsedList + " ns (" + (elapsedList / 1_000_000.0) + " ms)");
        System.out.println("MapRepository  -> encontrado: " + foundInMap.isPresent()
                + " | " + elapsedMap + " ns (" + (elapsedMap / 1_000_000.0) + " ms)");
    }

    private static void printSearchResult(String customerName, Optional<Transaction> result) {
        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Transação não encontrada para o cliente " + customerName)
        );
    }
}