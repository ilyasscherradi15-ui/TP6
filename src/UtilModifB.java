import  java.util.*;
import java.util.function.*;

public class UtilModifB {

    /**
     * Version précédente (A)
     */
    public static <T> Boolean andAll(List<Predicate<T>> pList, T obj) {
        for (Predicate<T> predicate : pList) {
            if (!predicate.test(obj)) {
                return false;
            }
        }
        return true;
    }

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
    public static void printFilter(List<Etudiant> students, Predicate<Etudiant> p) {
        for (Etudiant etudiant : students) {
            if (p.test(etudiant)) {
                System.out.println(etudiant);
            }
        }
    }
    public static void main(String[] args) {
        // Créer la liste d'étudiants
        List<Etudiant> estc = new ArrayList<>();
        estc.add(new Etudiant("Alaoui", "GI1", 2025, 17.7));
        estc.add(new Etudiant("Raissouni", "GI1", 2026, 12.8));
        estc.add(new Etudiant("Tahiri", "GI1", 2023, 15.3));
        estc.add(new Etudiant("Abidi", "GI2", 2024, 13.8));
        estc.add(new Etudiant("Merzouki", "GI2", 2023, 12.9));
        estc.add(new Etudiant("Ahmadi", "GI1", 2025, 12.23));

        // Créer la liste de prédicats
        List<Predicate<Etudiant>> predicate = new ArrayList<>();
        predicate.add(e -> e.getPromotion() == 2025);
        predicate.add(e -> e.getFiliere().equals("GI1"));
        predicate.add(e -> e.getNom().startsWith("A"));

        // Créer le prédicat combiné
       Predicate<Etudiant> predicatCombine = Util.andAll(predicate);

        // Afficher les étudiants qui satisfont le prédicat
        System.out.println("=== Étudiants de GI1, promotion 2025, nom commence par A ===");
        Util.printFilter(estc, predicatCombine);
    }

}