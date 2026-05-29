//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        // Créer la liste d'étudiants
        List<Etudiant> estc = new ArrayList<>();
        estc.add(new Etudiant("Alaoui", "GI1", 2025, 17.7));
        estc.add(new Etudiant("Raissouni", "GI1", 2026, 12.8));
        estc.add(new Etudiant("Tahiri", "GI1", 2023, 15.3));
        estc.add(new Etudiant("Abidi", "GI2", 2024, 13.8));
        estc.add(new Etudiant("Merzouki", "GI2", 2023, 12.9));
        estc.add(new Etudiant("Ahmadi", "GI1", 2025, 12.23));

        System.out.println("========== TEST QUESTION D ==========");
        List<Predicate<Etudiant>> predicats = new ArrayList<>();
        predicats.add(e -> e.getPromotion() == 2025);
        predicats.add(e -> e.getFiliere().equals("GI1"));
        predicats.add(e -> e.getNom().startsWith("A"));

        Predicate<Etudiant> predicatCombine = Util.andAll(predicats);
        Util.printFilter(estc, predicatCombine);

        System.out.println("\n========== TEST QUESTION E ==========");
        System.out.println("Avant décrémentation :");
        Util.applyAction(estc, System.out::println);

        Util.applyAction(estc, e -> e.setMoyenne(e.getMoyenne() - 1));

        System.out.println("\nAprès décrémentation :");
        Util.applyAction(estc, System.out::println);

        System.out.println("\n========== TEST QUESTION F ==========");
        // Remettre les valeurs d'origine
        estc.clear();
        estc.add(new Etudiant("Alaoui", "GI1", 2025, 17.7));
        estc.add(new Etudiant("Tahiri", "GI1", 2023, 11.8));
        estc.add(new Etudiant("Merzouki", "GI2", 2023, 11.9));

        System.out.println("Avant rattrapage :");
        Util.applyAction(estc, System.out::println);

        Predicate<Etudiant> aRacheter = e -> e.getMoyenne() >= 11.75 && e.getMoyenne() < 12;
        Consumer<Etudiant> mettreA12 = e -> e.setMoyenne(12.0);
        Util.processIf(estc, aRacheter, mettreA12);

        System.out.println("\nAprès rattrapage :");
        Util.applyAction(estc, System.out::println);

        System.out.println("\n========== TEST QUESTION G ==========");
        List<Etudiant> estc2 = new ArrayList<>();
        estc2.add(new Etudiant("alaoui", "GI1", 2025, 17.7));
        estc2.add(new Etudiant("raissouni", "GI1", 2026, 12.8));

        System.out .println("Liste originale :");
        Util.applyAction(estc2, System.out::println);

        EtudiantTransformer transformer = e -> {
            String nomCapitalize = e.getNom().substring(0, 1).toUpperCase() +
                    e.getNom().substring(1);
            return new Etudiant(nomCapitalize, e.getFiliere(),

                    e.getPromotion() + 1, e.getMoyenne());
        };

        List<Etudiant> estcTransforme = Util.transformAll(estc2, transformer);

        System.out.println("\nListe transformée :");
        Util.applyAction(estcTransforme, System.out::println);
    }
}
