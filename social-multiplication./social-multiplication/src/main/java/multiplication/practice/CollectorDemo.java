package multiplication.practice;

import io.micrometer.observation.Observation;

import java.util.*;

import static java.util.stream.Collectors.*;

public class CollectorDemo {
    public static void main(String[] args) {
        Helper helper = new Helper();
        List<Dish> menu = helper.getMenu();
        Comparator<Dish> dishComparator = Comparator.comparingInt(Dish::getCalories);
        Optional<Dish> maxCaloryDish = menu.stream().collect(maxBy(dishComparator));
        System.out.println("max calory dish: " + maxCaloryDish.orElseThrow());
        Integer totalCalories = menu.stream().collect(summingInt(Dish::getCalories));
        System.out.println("total calories on menu: " + totalCalories);
        IntSummaryStatistics stats = menu.stream().collect(summarizingInt(Dish::getCalories));
        System.out.println("statistics : " + stats);


        Map<Dish.Type, Map<String, List<Dish>>> collect = menu.stream().collect(groupingBy(Dish::getType, groupingBy(dish -> {

            if (dish.getCalories() >= 400) {
                return "Normal";

            } else if (dish.getCalories() >= 700) {
                return "Normal";
            } else return "High";

        })));

        Map<Boolean, List<Dish>> vegNonVeg = menu.stream().collect(partitioningBy(Dish::isVegetarian, toList()));
        System.out.println("veg non veg" +vegNonVeg.values());

        Map<String,Map<Dish.Type, Map<String, List<Dish>>>> data =new HashMap<>();
        data.put("test",collect);
        System.out.println(data.values());

        System.out.println(collect.values()+"data");
        System.out.println(collect.get(Dish.Type.MEAT));
        System.out.println(collect.get(Dish.Type.FISH));
        System.out.println(collect.get(Dish.Type.OTHER));

    }
}
