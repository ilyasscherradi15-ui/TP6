public class Exercice {
    public static void main(String[] args) {
        @FunctionalInterface
         interface Predicate<T> {
            boolean test(T t);
        }
        Predicate<Integer> isPositiveAndEven = n -> n > 0 && n % 2 == 0;

        // Tests
        System.out.println(isPositiveAndEven.test(8));
        System.out.println(isPositiveAndEven.test(5));
        System.out.println(isPositiveAndEven.test(-4));
        System.out.println(isPositiveAndEven.test(0));
        System.out.println(isPositiveAndEven.test(-3));
        System.out.println(isPositiveAndEven.test(12));
    }
}
