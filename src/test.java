import java.util.*;
import java.util.function.*;

public class test {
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
        List<Predicate<Etudiant>> predicats = new ArrayList<>();
        predicats.add(e -> e.getPromotion() == 2025);
        predicats.add(e -> e.getFiliere().equals("GI1"));
        predicats.add(e -> e.getNom().startsWith("A"));

        // Créer le prédicat combiné
        Predicate<Etudiant> predicatCombine = Util.andAll(predicats);

        // Afficher les étudiants qui satisfont le prédicat
        System.out.println("=== Étudiants de GI1, promotion 2025, nom commence par A ===");
        Util.printFilter(estc, predicatCombine);
    }
}