package future;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class Shop {
    private String name;

    public Shop(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Future<Double> getPrice(String productName)   {
        CompletableFuture<Double> futurePrice = new CompletableFuture<>();
        new Thread(() -> {
            try{
                Double price = calculatePrice(productName);
                futurePrice.complete(price);
            } catch (Exception ex) {
               futurePrice.completeExceptionally(ex);
            }


        }).start();

        return futurePrice;

    }
    /***
     * this dose the same task but uses the factory method removing the boilerplate code.
     * or we can just use the factory method to supply completable future using lambda function
     *
     ***/

    public Future<Double> getAsyncPrice(String productName){

       return CompletableFuture.supplyAsync(()->calculatePrice(productName));
    }




    private final Double calculatePrice(String productName) {
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return new Random().nextDouble() * productName.charAt(0) + productName.charAt(1);

    }
}
