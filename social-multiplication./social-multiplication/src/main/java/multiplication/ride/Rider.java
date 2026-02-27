package multiplication.ride;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

public class Rider {
    private String name;

    public Rider() {
    }

    public Rider(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

//    public Future<Double> findFairAsync(String destination) {
//        CompletableFuture<Double> futurePrice = new CompletableFuture<>();
//
//        new Thread(() -> {
//            try {
//                futurePrice.complete(calculateFair(destination));
//            } catch (Exception e) {
//                futurePrice.completeExceptionally(e);
//            }
//        }).start();
//
//
//        return futurePrice;
//
//    }


    /***
     * the above class by using factory method supplyAsync.
     *
     * ***/
    public String findFairAsync(String destination) {
        //return CompletableFuture.supplyAsync(() -> calculateFair(destination));

         Double fair=calculateFair(destination);
         Discount.Code code= Discount.Code.values()[new Random().nextInt(Discount.Code.values().length)];
         return String.format("%s:%.2f:%s",name,fair,code);


    }


    private Double calculateFair(String destination) {


        delay();

        return new Random().nextDouble() + destination.charAt(0) + destination.charAt(1);
    }

    public static final void delay() {

        try {
            Thread.sleep(10000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
