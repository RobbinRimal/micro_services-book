package multiplication.practice;

import io.micrometer.observation.Observation;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Mani {
    public static void main(String[] args) throws IOException {
//        List<Apple> appleList = List.of(new Apple("small", 20), new Apple("big", 160), new Apple("big", 150));
//
//        Grading<Apple> grading = new Grading<>();
//        List<Apple> appleLargerThan150 = grading.gradeApple(appleList, (Apple apple) -> apple.getWeigh() > 150);
//        List<Apple> smallAppleOnly = grading.gradeApple(appleList, (Apple apple) -> apple.getSize().equals("big"));
////        List<Apple> compareByWeight=grading.gradeApple(appleList,
////                (Apple a1,Apple a2)->a1.getWeigh().compareTo(a2.getWeigh()));
//        Consumer<List<Apple>> listConsumer = (List<Apple> list) -> list.forEach(x -> System.out.println(x.toString()));
//        listConsumer.accept(appleLargerThan150);
//        listConsumer.accept(smallAppleOnly);
//
//        BufferReaderServices bufferReaderServices=new BufferReaderServices();
//       String oneLine= bufferReaderServices.getBufferReader(BufferedReader::readLine );
//        String allLine= bufferReaderServices.getBufferReader((BufferedReader br)->br.readLine()+" " +br.readLine() );
//
//        System.out.println(oneLine);
//        System.out.println(allLine);
        Helper helper=new Helper();
       // helper.getOnlyMeat();
        helper.getMenuSortedByCalory();
    }
}
