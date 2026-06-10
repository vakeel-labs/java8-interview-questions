package section4;

import model.Transaction;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Total amount per transaction category — use groupingBy(category, Collectors.summingInt(amount))
public class Q42_TransactionSumByCategory {

    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
            new Transaction(1,  "FOOD",       500),
            new Transaction(2,  "TRAVEL",    3000),
            new Transaction(3,  "SHOPPING",  1200),
            new Transaction(4,  "FOOD",       700),
            new Transaction(5,  "TRAVEL",    2500),
            new Transaction(6,  "UTILITIES", 1800),
            new Transaction(7,  "SHOPPING",  1600),
            new Transaction(8,  "TRAVEL",    3000),
            new Transaction(9,  "UTILITIES", 1400),
            new Transaction(10, "FOOD",       300)
        );
        // FOOD=1500   TRAVEL=8500   SHOPPING=2800   UTILITIES=3200
        // Expected: {FOOD=1500, TRAVEL=8500, SHOPPING=2800, UTILITIES=3200}

        Map<String, IntSummaryStatistics> collect = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getCategory, Collectors.summarizingInt(Transaction::getAmount)));
        System.out.println(collect);

    }
}
