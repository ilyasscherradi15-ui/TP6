import java.util.*;
import java.util.function.*;

public class Util {

    // Question 2.A
    public static <T> Boolean andAll(List<Predicate<T>> pList, T obj) {
        for (Predicate<T> predicate : pList) {
            if (!predicate.test(obj)) {
                return false;
            }
        }
        return true;
    }

    // Question 2.B
    public static <T> Predicate<T> andAll(List<Predicate<T>> pList) {
        return obj -> {
            for (Predicate<T> predicate : pList) {
                if (!predicate.test(obj)) {
                    return false;
                }
            }
            return true;
        };
    }

    // Question 2.C
    public static void printFilter(List<Etudiant> students, Predicate<Etudiant> p) {
        for (Etudiant etudiant : students) {
            if (p.test(etudiant)) {
                System.out.println(etudiant);
            }
        }
    }

    // Question 2.E
    public static void applyAction(List<Etudiant> students, Consumer<Etudiant> action) {
        for (Etudiant etudiant : students) {
            action.accept(etudiant);
        }
    }

    // Question 2.F
    public static void processIf(List<Etudiant> students, Predicate<Etudiant> p, Consumer<Etudiant> action) {
        for (Etudiant etudiant : students) {
            if (p.test(etudiant)) {
                action.accept(etudiant);
            }
        }
    }

    // Question 2.G
    public static List<Etudiant> transformAll(List<Etudiant> students, EtudiantTransformer transformer) {
        List<Etudiant> resultat = new ArrayList<>();
        for (Etudiant etudiant : students) {
            resultat.add(transformer.transform(etudiant));
        }
        return resultat;
    }
}