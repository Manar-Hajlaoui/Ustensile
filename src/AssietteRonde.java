public class AssietteRonde extends Assiette {
    private double rayon;

    public AssietteRonde(int annee, double rayon) {
        super(annee);
        this.rayon = rayon;
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public double calculerSurface() {
        return 3.14 * rayon * rayon;
    }

    // Ajout demandé : calculerValeur dans AssietteRonde
    @Override
    public double calculerValeur() {
        int anneeActuelle = java.time.Year.now().getValue();
        int age = anneeActuelle - getAnnee();

        if (age < 50) return 0;

        return age - 50;
    }
}
