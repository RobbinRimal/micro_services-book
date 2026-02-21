package multiplication.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;


public class Helper {


    public List<Dish> getMenu() {

        return Arrays.asList(
                new Dish("pork", false, 800, Dish.Type.MEAT),
                new Dish("beef", false, 700, Dish.Type.MEAT),
                new Dish("chicken", false, 400, Dish.Type.MEAT),
                new Dish("french fries", true, 530, Dish.Type.OTHER),
                new Dish("rice", true, 350, Dish.Type.OTHER),
                new Dish("season fruit", true, 120, Dish.Type.OTHER),
                new Dish("pizza", true, 550, Dish.Type.OTHER),
                new Dish("prawns", false, 300, Dish.Type.FISH),
                new Dish("salmon", false, 450, Dish.Type.FISH));


    }


    public void getOnlyMeat() {
        getMenu().stream()
                .filter(dish -> dish.getType().equals(Dish.Type.MEAT))
                .map(Dish::getName)
                .sorted()
                .limit(2)
                .forEach(System.out::println);
    }

    public void getMenuSortedByCalory() {
        getMenu().stream()
                .sorted(Comparator.comparing(Dish::getCalories)
                        .reversed()).limit(3).forEach(System.out::println);


        List<Dish> alist = getMenu().stream().
                sorted((a, b) -> Integer.compare(a.getCalories(), b.getCalories())).limit(3).toList();
        alist.stream().forEach(System.out::println);


        List<Integer> numbers1 = Arrays.asList(1, 2, 3);
        List<Integer> numbers2 = Arrays.asList(3, 4);
        List<int[]> pairs =
                numbers1.stream()
                        .flatMap(i -> numbers2.stream()
                                .map(j -> new int[]{i, j})
                        )
                        .collect(toList());
        System.out.println("total calories is "+       getMenu().stream().map(Dish::getCalories).reduce(0,(a,b)->a+b));
        System.out.println("total non veg calories is "+getMenu().stream().filter(x-> !x.isVegetarian()).map(Dish::getCalories).reduce(0,(x,y)->x+y));
        System.out.println("total  veg dish "+getMenu().stream().filter(Dish::isVegetarian).map(x->1).reduce(0,(a,b)->a+b));
        System.out.println("total non-veg dish "+getMenu().stream().filter(x->!x.isVegetarian()).map(x->1).reduce(0,(a,b)->a+b));


    }
}
