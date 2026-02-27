package multiplication.ride;

import lombok.SneakyThrows;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class Main {
    @SneakyThrows
    public static void main(String[] args)  {
        System.out.println("rider on!");
        Rider rider = new Rider("jamal");
        var start = System.nanoTime();

//        String charali = rider.findFairAsync("charali");
//        System.out.println("Start time :" + (System.nanoTime() - start) / 1000000 + "msec");
//
//        System.out.println(charali);
//        System.out.println("End time :" + (System.nanoTime() - start) / 1000000 + "msec");
//
//
//        System.out.println("second test");
//
//
//        List<String> sanischere = new services().findPricesParallel("sanischere");
//        sanischere.stream().forEach(System.out::println);
//        System.out.println("End time :" + (System.nanoTime() - start) / 1000000 + "msec");
//        System.out.println("with discount!!");
//        List<String> salbari=new services().findPrices("salbari");
//        salbari.stream().forEach(System.out::println);
        System.out.println("with discount!!2");
        List<String> salbari=new services().findPricesWithFuture("salbari");
        salbari.stream().forEach(System.out::println);
    }
}
