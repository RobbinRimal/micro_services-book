package future;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Stream;

public class FutureAPI {
    public static void main(String[] args) throws InterruptedException {
        Shop shop1= new Shop("bajako pasal");
        Long start=System.nanoTime();
        System.out.println("start: "+start/1000000);
        Future<Double> futurePrice = shop1.getPrice("underware");
        Future<Double> futurePrice1=shop1.getAsyncPrice("Leather jacket");
        try {
            Double price = futurePrice.get();
            Double price1 = futurePrice1.get();
            System.out.println("The price is "+price);
            System.out.println("The price is "+price1);
            Long end =System.nanoTime();
            System.out.println("end: "+end/1000000);
            System.out.println("duration "+(end-start)/1000000);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        List<String> prices = new Helper().findPrices("iphone 27 pro max");
        prices.forEach(System.out::println);

        List<String>chadditBanayan = new Helper().getQuota("chaddit banayan");

        chadditBanayan.stream().forEach(System.out::println);

    CompletableFuture<Stream<String>> completableFuture=new CompletableFuture<>();

    }


}
