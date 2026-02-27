package multiplication.ride;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class services {
    List<Rider> riders = List.of(new Rider("toor"), new Rider("roos"),
            new Rider("kernal"), new Rider("stond head"), new Rider("Dhead"));


private  final  Executor executor= Executors.newFixedThreadPool(Integer.min(riders.size(), 100), new ThreadFactory() {
    @Override
    public Thread newThread(Runnable r) {
        Thread thread= new Thread(r);
        thread.setDaemon(true);
        return thread;

    }
});


    public List<String> findPricesParallel(String product) {
        List<CompletableFuture<String>> collectFuture = riders.stream()
                .map(shop -> CompletableFuture.supplyAsync(() ->
                        shop.getName() + " price is " +
                                shop.findFairAsync(product),executor

                )).collect(toList());

    return     collectFuture.stream().map(CompletableFuture::join).collect(toList());


    }
public  List<String> findPrices(String product){
        return riders.stream().map(x->x.findFairAsync(product))
                .map(Quote::parse)
                .map(Discount::applyDiscount)
                .collect(toList());
}
    public  List<String> findPricesWithFuture(String product){
        List<CompletableFuture<String>> thePriceFuture=riders.stream().map(x->
                CompletableFuture.supplyAsync(()->x.findFairAsync(product),executor))
                .map(future->future.thenApply(Quote::parse))
                .map(future->future.thenCompose(quote->CompletableFuture.supplyAsync(()->Discount.applyDiscount(quote))))
                .toList();
        return thePriceFuture.stream().map(CompletableFuture::join).toList();


    }
}