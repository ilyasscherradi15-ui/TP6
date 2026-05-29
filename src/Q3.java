import java.util.function.Function;

public class Q3 {
    public static void main(String[] args) {

        //Function<String, Integer> stringLength = s -> s.length();
        Function<String,Integer> stringLength =String::length;


        System.out.println("Longueur de 'Java' : " + stringLength.apply("Java"));
        System.out.println("Longueur de 'ENSATe' : " + stringLength.apply("ENSATe"));
        System.out.println("Longueur de 'Programmation' : " + stringLength.apply("Programmation"));
    }
}