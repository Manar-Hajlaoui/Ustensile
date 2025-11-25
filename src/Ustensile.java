public abstract class Ustensile {
    private int annee;

    public Ustensile(int annee) {
        this.annee = annee;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public double calculerValeur() {
        int anneeActuelle = java.time.Year.now().getValue();
        int age = anneeActuelle - annee;

        if (age < 50) return 0;

        return age - 50;
    }
}
