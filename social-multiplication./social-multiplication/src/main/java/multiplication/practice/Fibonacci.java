package multiplication.practice;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Fibonacci {
    public static void main(String[] args) {
        IntStream intStream = IntStream.rangeClosed(1, 100);

//        a=0;
//        b=1;
//        c=a+b;
//        a=b;
//        b=c;

        Stream.iterate(0,a->a+1).limit(10).forEach(System.out::println);


    }
}
