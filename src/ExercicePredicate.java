
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ExercicePredicate {
    public static void main(String[] args) {

        Predicate<Integer> isPositiveAndEven = n -> n > 0 && n % 2 == 0;


        List<Integer> numbers = Arrays.asList(12, 7, -4, 20, 5, 18, -3, 11, 24);
        numbers.stream().filter(isPositiveAndEven).forEach(System.out::println);
        //List<Integer> filtered = numbers.stream().filter(isPositiveAndEven).collect(Collectors.toList());
       // System.out.println("Liste originale:"+numbers);
        System.out.printf("---------------\n");
        numbers.forEach(System.out::println);
    }
}