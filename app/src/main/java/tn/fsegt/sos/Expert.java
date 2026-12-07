package tn.fsegt.sos;

// El classe hedhi temthel kol expert mawjoud fel application
public final class Expert {

    // Houni 7attina les informations mta3 kol expert
    public final String nom;
    public final String specialite;
    public final double tarifHoraire;
    public final String telephone;
    public final String email;

    // Les coordonnees GPS bech na3rfou win mawjoud el expert
    public final double latitude;
    public final double longitude;

    // Bech na3rfou ken el expert disponible wala le
    public final boolean estDisponible;

    // Taswira elli temthel specialite mta3 el expert
    public final int iconeResId;

    // Constructeur bech na3mlou expert jdid bel informations mte3ou
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email, double latitude,
                  double longitude, boolean estDisponible,
                  int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // Naffichiw el soum bel dinar tunisien lel se3a
    public String prix() {
        return java.math.BigDecimal.valueOf(tarifHoraire)
                .stripTrailingZeros()
                .toPlainString()
                .replace('.', ',') + " DT/h";
    }
}