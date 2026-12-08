package tn.fsegt.sos;

import android.content.Intent;

// El classe hedhi bech t3awenna n3addiw les informations
// men MainActivity lel DetailActivity
public final class Passage {

    // Les initiales mte3i Eya-T-Allah Ghrairi
    public static final String P = "ETAG_";

    // El signature elli bech tet7at fi e5er demande de devis
    public static final String SIGNATURE = "Eya-T-Allah Ghrairi";

    // Methode bech nab3thou les informations mta3 el expert
    public static void envoyer(Intent i, Expert e,
                               int position, int total) {

        // Nab3thou les informations personnelles
        i.putExtra(P + "NOM", e.nom);
        i.putExtra(P + "SPECIALITE", e.specialite);
        i.putExtra(P + "TARIF", e.tarifHoraire);

        // Nab3thou les informations de contact
        i.putExtra(P + "TEL", e.telephone);
        i.putExtra(P + "EMAIL", e.email);

        // Nab3thou les coordonnees GPS
        i.putExtra(P + "LAT", e.latitude);
        i.putExtra(P + "LON", e.longitude);

        // Nab3thou disponibilite w taswira mta3 el expert
        i.putExtra(P + "DISPO", e.estDisponible);
        i.putExtra(P + "ICONE", e.iconeResId);

        // Nab3thou position mte3ou wel nombre total
        // mta3 les experts elli dhahrin fel liste
        i.putExtra(P + "POSITION", position);
        i.putExtra(P + "TOTAL", total);
    }

    // Methode bech nrajj3ou les informations fel DetailActivity
    public static Expert lire(Intent i) {

        // Nesta3mlou nafs les cles elli b3athna bihom
        return new Expert(
                i.getStringExtra(P + "NOM"),
                i.getStringExtra(P + "SPECIALITE"),
                i.getDoubleExtra(P + "TARIF", 0),
                i.getStringExtra(P + "TEL"),
                i.getStringExtra(P + "EMAIL"),
                i.getDoubleExtra(P + "LAT", 0),
                i.getDoubleExtra(P + "LON", 0),
                i.getBooleanExtra(P + "DISPO", false),
                i.getIntExtra(P + "ICONE", 0)
        );
    }
}