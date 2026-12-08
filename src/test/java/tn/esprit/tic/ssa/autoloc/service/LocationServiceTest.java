package tn.esprit.tic.ssa.autoloc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LocationServiceTest {

    private LocationService service;

    @BeforeEach
    void setUp() {
        service = new LocationService();
    }

    @Test
    void calculerPrix_courteDuree_sansReduction() {
        assertEquals(150.0, service.calculerPrix(3, 50.0), 0.001);
    }

    @Test
    void calculerPrix_longueDuree_avecReduction10Pourcent() {
        assertEquals(315.0, service.calculerPrix(7, 50.0), 0.001);
    }

    @Test
    void calculerPrix_sixJours_pasDeReduction() {
        assertEquals(300.0, service.calculerPrix(6, 50.0), 0.001);
    }

    @Test
    void calculerPrix_tarifZero_retourneZero() {
        assertEquals(0.0, service.calculerPrix(10, 0.0), 0.001);
    }

    @Test
    void calculerPrix_joursInvalides_leveException() {
        assertThrows(IllegalArgumentException.class, () -> service.calculerPrix(0, 50.0));
        assertThrows(IllegalArgumentException.class, () -> service.calculerPrix(-2, 50.0));
    }

    @Test
    void calculerPrix_tarifNegatif_leveException() {
        assertThrows(IllegalArgumentException.class, () -> service.calculerPrix(3, -10.0));
    }

    @Test
    void estDisponible_voitureLibre_retourneVrai() {
        assertTrue(service.estDisponible(false, false));
    }

    @Test
    void estDisponible_voitureLouee_retourneFaux() {
        assertFalse(service.estDisponible(true, false));
    }

    @Test
    void estDisponible_voitureEnMaintenance_retourneFaux() {
        assertFalse(service.estDisponible(false, true));
        assertFalse(service.estDisponible(true, true));
    }
}
