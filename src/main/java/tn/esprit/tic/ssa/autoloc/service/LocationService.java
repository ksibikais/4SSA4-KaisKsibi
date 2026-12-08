package tn.esprit.tic.ssa.autoloc.service;

/**
 * Logique metier simple de l'application de location de voitures (autoloc).
 */
public class LocationService {

    public static final int SEUIL_LONGUE_DUREE = 7;
    public static final double REDUCTION_LONGUE_DUREE = 0.10;

    /**
     * Calcule le prix total d'une location.
     * Une reduction de 10 % est appliquee a partir de 7 jours.
     */
    public double calculerPrix(int jours, double tarifJournalier) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit etre positif");
        }
        if (tarifJournalier < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas etre negatif");
        }
        double total = jours * tarifJournalier;
        if (jours >= SEUIL_LONGUE_DUREE) {
            total = total * (1 - REDUCTION_LONGUE_DUREE);
        }
        return total;
    }

    /**
     * Une voiture est disponible si elle n'est ni louee ni en maintenance.
     */
    public boolean estDisponible(boolean louee, boolean enMaintenance) {
        return !louee && !enMaintenance;
    }
}
