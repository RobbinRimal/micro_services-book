package multiplication.practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Grading<T> {

    public List<T> gradeApple(List<T> appleList, Predicate<T> predicate){
        return appleList.stream().filter(predicate).toList();
    }

    public List<T> gradeApple(List<T> appleList, Comparator<T> comparator){
        List<T> gradedList=new ArrayList<>();

        return gradedList;
    }

}
