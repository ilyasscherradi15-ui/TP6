import java.util.List;
import java.util.function.Consumer;

public class Q7 {

    // Méthode générique afficherListe
    static <T> void afficherListe(List<T> liste, Consumer<? super T> action) {
      /* for (T element : liste) {
            action.accept(element);
        }
    */
    liste.forEach(x->action.accept(x));
    //liste.forEach(action);
    }


    public static void main(String[] args) {

        System.out.println("=== Test avec liste d'entiers ===");
        List<Integer> nombres = List.of(10, 20, 30, 40, 50);

        //Consumer<Integer> afficherEntier = n -> System.out.println("Nombre : " + n);
        afficherListe(nombres,n -> System.out.println("Nombre :"+n));


        System.out.println("\n=== Test avec liste de chaînes ===");
        List<String> mots = List.of("Java", "Lambda", "Consumer");

        Consumer<String> afficherChaine = s -> System.out.println("Message : " + s);
        afficherListe(mots, afficherChaine);
    }
}