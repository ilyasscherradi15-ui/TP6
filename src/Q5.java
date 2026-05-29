import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Q5 {

    static <T, R> List<R> transformer(List<T> liste, Function<? super T, ? extends R> fonction) {
        List<R> resultat = new ArrayList<>();
        for (T element : liste) {
            resultat.add(fonction.apply(element));
        }
        return resultat;
    }

    public static void main(String[] args) {

        List<String> mots = List.of("java", "lambda", "stream");

        System.out.println("Liste initiale :");
        System.out.println(mots);

        // Test 1 : Longueur de chaque chaîne
        List<Integer> getLength=transformer(mots,s -> s.length());
        //Function<String, Integer> getLength = s -> s.length();
        //List<Integer> longueurs=transformer(mots,getLength);
        System.out.println(getLength);
        //System.out.println("\nLongueurs :");
        //System.out.println(longueurs);


        //Function<String, String> toUpperCase = s -> s.toUpperCase();
        //Function<String,String> toUpperCase=String::toUpperCase;
        List<String> toUpperCase=transformer(mots,s -> s.toUpperCase());
        //List<String> majuscules = transformer(mots, toUpperCase);
        System.out.println(toUpperCase);
       // System.out.println("\nMajuscules :");
       // System.out.println(majuscules);
    }
}