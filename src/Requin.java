public class Requin extends Animal implements Nourrissable {

    private String espece;
    private double longueur;

    public Requin(String nom, int age, double poids,
                  String espece, double longueur) {
        super(nom, age, poids, "Poisson");
        this.espece = espece;
        this.longueur = longueur;
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " ... (silence) ... 🦈");
    }

    @Override
    public void manger(String nourriture) {
        System.out.println(getNom() + " gobe : " + nourriture + " 🐟");
    }

    @Override
    public double getRationJournaliere() {
        return getPoids() * 0.02;  // 2% pour les requins
    }

    public void nager() {
        System.out.println(getNom() + " nage silencieusement... 🌊");
    }

    @Override
    public String toString() {
        return super.toString() + " | " + espece + " " + longueur + "m";
    }
}