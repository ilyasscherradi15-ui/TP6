import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Q4 {

    // Méthode générique transformer
    static <T, R> List<R> transformer(List<T> liste, Function<? super T, ? extends R> fonction) {
        List<R> resultat = new ArrayList<>();
        for (T element : liste) {
            resultat.add(fonction.apply(element));
        }
        return resultat;
    }

    public static void main(String[] args) {
        // Test simple
        List<String> mots = List.of("Java", "Lambda", "Stream");

        Function<String, Integer> getLength = s -> s.length();
        List<Integer> longueurs = transformer(mots, getLength);

        System.out.println("Liste initiale : " + mots);
        System.out.println("Longueurs : " + longueurs);
    }
}