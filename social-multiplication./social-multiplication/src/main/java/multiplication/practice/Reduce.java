package multiplication.practice;

import lombok.val;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Reduce {
    Trader raoul = new Trader("Raoul", "Cambridge");
    Trader mario = new Trader("Mario", "Milan");
    Trader alan = new Trader("Alan", "Cambridge");
    Trader brian = new Trader("Brian", "Cambridge");
    List<Transaction> transactions = Arrays.asList(
            new Transaction(brian, 2011, 300),
            new Transaction(raoul, 2012, 1000),
            new Transaction(raoul, 2011, 400),
            new Transaction(mario, 2012, 710),
            new Transaction(mario, 2012, 700),
            new Transaction(alan, 2012, 950)
    );


    public void homework() {
//Find all transactions in the year 2011 and sort them by value (small to high).


        val byTransactions = transactions.stream()
                .filter(x -> x.getYear() == 2011)
                .sorted(Comparator.comparing(Transaction::getValue)
                .reversed());
        byTransactions.forEach(System.out::println);

        //2. What are all the unique cities where the traders work?
      val listcity=  transactions.stream()

                .map(x->x.getTrader().getCity()).distinct().toList();

      listcity.stream().forEach(System.out::println);

      //Find all traders from Cambridge and sort them by name.

        val fromCambridge=transactions.stream()
                .filter(x->x.getTrader().getCity()=="Cambridge")
                .sorted(Comparator.comparing(x->x.getTrader().getName()))
                .map(n->n.getTrader().getName()).distinct()
                .toList();
        fromCambridge.forEach(System.out::println);

        var sorted = transactions.stream().map(t -> t.getTrader().getName()).distinct()
                .sorted(Comparator.comparing(x -> x)).toList();
        System.out.println(sorted);
        //transactions.stream().filter(x->x.getTrader().getCity()=="Milan").findAny()
        System.out.println(transactions.stream().filter(x->x.getTrader().getCity()=="Milan").findAny());

        //Print all transactions’ values from the traders living in Cambridge
        transactions.stream().filter(x->x.getTrader().getCity()=="Cambridge")
                .forEach(System.out::println);
//What’s the highest value of all the transactions?
        transactions.stream().max((x,y)->Integer.compare(x.getValue(),y.getValue())).ifPresent(System.out::println);

        //8. Find the transaction with the smallest value.
        transactions.stream().min((x,y)->Integer.compare(x.getValue(),y.getValue())).ifPresent(System.out::println);

        //group transaction based on user name
        Map<String, List<Transaction>> transactionsByCurrencies =
                transactions.stream().collect(Collectors.groupingBy(x->x.getTrader().getName()));

        transactions.stream().max(Comparator.comparing(Transaction::getValue));


        Map<String, Integer> collect = transactions.stream()
                .collect(groupingBy(x -> x.getTrader().getCity(),
                        summingInt(Transaction::getValue)));


        Map<String, Map<Integer, List<Transaction>>> collect1 = transactions.stream()
                .collect(groupingBy(x -> x.getTrader().getCity(), groupingBy(Transaction::getYear)));

        Map<String, List<String>> collect2 = transactions.stream()
                .collect(groupingBy(x -> x.getTrader().getCity(), mapping(transaction -> {

                    if (transaction.getValue() > 400) return "stupid";
                    else return "not stupid";
                }, toList())));


        transactions.stream().collect(partitioningBy(z->z.getValue()>500));
        Map<String, Map<Boolean, List<Transaction>>> result = transactions.stream()
                .collect(groupingBy(
                        t -> t.getTrader().getCity(),           // Level 1: Group by City
                        partitioningBy(t -> t.getValue() > 400) // Level 2: Partition by value
                ));

    }

    public static void main(String[] args) {
        Reduce reduce = new Reduce();
        reduce.homework();

    }

}
