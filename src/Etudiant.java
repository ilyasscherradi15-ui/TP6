public class Etudiant {
    // Attributs
    private String nom;
    private String filiere;
    private int promotion;
    private double moyenne;

    // Constructeur par défaut
    public Etudiant() {
    }

    // Constructeur avec paramètres
    public Etudiant(String nom, String filiere, int promotion, double moyenne) {
        this.nom = nom;
        this.filiere = filiere;
        this.promotion = promotion;
        this.moyenne = moyenne;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getFiliere() {
        return filiere;
    }

    public int getPromotion() {
        return promotion;
    }

    public double getMoyenne() {
        return moyenne;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public void setPromotion(int promotion) {
        this.promotion = promotion;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }

    // toString
    @Override
    public String toString() {
        return "Etudiant{" +
                "nom='" + nom + '\'' +
                ", filiere='" + filiere + '\'' +
                ", promotion=" + promotion +
                ", moyenne=" + moyenne +
                '}';
    }
}