public class Collection {

    public static void main(String[] args) {

        Ustensile[] us = new Ustensile[5];

        us[0] = new AssietteRonde(1943, 5);
        us[1] = new AssietteCarree(1950, 6);
        us[2] = new Cuillere(1990, 12);
        us[3] = new Cuillere(1930, 15);
        us[4] = new AssietteRonde(1920, 8);

        afficherCuilleres(us);
        afficherSurfaceAssiettes(us);
        afficherValeurTotale(us);
    }

    public static void afficherCuilleres(Ustensile[] us) {
        int compteur = 0;
        for (Ustensile u : us) {
            if (u instanceof Cuillere) {
                compteur++;
            }
        }
        System.out.println("Il y a " + compteur + " cuillères.");
    }

    public static void afficherSurfaceAssiettes(Ustensile[] us) {
        double total = 0;

        for (Ustensile u : us) {
            if (u instanceof Assiette) {
                total += ((Assiette) u).calculerSurface();
            }
        }

        System.out.println("Surface totale des assiettes : " + total);
    }

    public static void afficherValeurTotale(Ustensile[] us) {
        double total = 0;

        for (Ustensile u : us) {
            total += u.calculerValeur();
        }

        System.out.println("Valeur totale de la collection : " + total);
    }
}
