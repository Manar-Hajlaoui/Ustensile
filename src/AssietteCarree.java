public class AssietteCarree extends Assiette {
    private double cote;

    public AssietteCarree(int annee, double cote) {
        super(annee);
        this.cote = cote;
    }

    public double getCote() {
        return cote;
    }

    public void setCote(double cote) {
        this.cote = cote;
    }

    @Override
    public double calculerSurface() {
        return cote * cote;
    }

    // Valeur = 5 × valeur d'une assiette ronde
    @Override
    public double calculerValeur() {
        return 5 * super.calculerValeur();
    }
}
