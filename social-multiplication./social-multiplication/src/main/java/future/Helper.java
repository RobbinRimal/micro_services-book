package future;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Helper {
  private   List<Shop> shops = Arrays.asList(new Shop("BestPrice"),
            new Shop("LetsSaveBig"),
            new Shop("MyFavoriteShop"),
            new Shop("BuyItAll"));

    public List<Shop> getShops() {
        return shops;
    }

    public List<String> findPrices(String product) {



        return shops.parallelStream()
                .map(x -> {
                    try {
                        return x.getName() + " price is : " + x.getAsyncPrice(product).get();
                    } catch (InterruptedException | ExecutionException e) {
                        return x.getName() + " price is : Error fetching price";
                    }
                })
                .collect(toList());




    }

    /**
     * making the above method  return List<CompletableFuture<String>> insted of string
     *
     *
     */
    public List<String> findPrices_inFuture(String product){
        List<CompletableFuture<String>> priceFuture = shops.parallelStream()
                .map(s -> CompletableFuture.supplyAsync(
                        () -> String.format("%s price is %s", s.getName(), s.getPrice(product))

                )).collect(toList());
        return priceFuture.stream().map(CompletableFuture::join).collect(toList());
    }

    public List<String> getQuota(String productName){
        List<CompletableFuture<String>> futureList=
                shops.stream().map(
                        shop -> {
                            return CompletableFuture.supplyAsync(()-> shop.getClass()+" price " +shop.getAsyncPrice(productName));

                        }).toList();


        return futureList.stream().map(CompletableFuture::join).toList();
    }



}
