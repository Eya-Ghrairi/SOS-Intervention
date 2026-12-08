package tn.fsegt.sos;

import java.util.ArrayList;

// El classe hedhi fiha liste mta3 les experts
public final class Catalogue {

    // Methode bech n7adhrou les experts ki tet7al l'application
    public static ArrayList<Expert> charger() {

        // Na3mlou liste fergha bech n3amrouha bel experts
        ArrayList<Expert> liste = new ArrayList<>();

        // 1 - Plombier disponible
        liste.add(new Expert(
                "Amel Ben Ali", "Plomberie", 45,
                "+21600000001", "expert1@example.com",
                36.793, 10.144, true, R.drawable.eau));

        // 2 - Electricien moch disponible w soumou akther men 50 DT
        liste.add(new Expert(
                "Sami Mansour", "Électricité", 65,
                "+21600000002", "expert2@example.com",
                36.796, 10.148, false, R.drawable.elec));

        // 3 - Serruriere moch disponible w soumha 50 DT bedhabt
        liste.add(new Expert(
                "Lina Saïdi", "Serrurerie", 50,
                "+21600000003", "expert3@example.com",
                36.799, 10.152, false, R.drawable.cle));

        // 4 - Technicien telecom disponible
        liste.add(new Expert(
                "Fares Ayari", "Télécom", 70,
                "+21600000004", "expert4@example.com",
                36.802, 10.156, true, R.drawable.tel));

        // 5 - Specialiste fel climatisation
        liste.add(new Expert(
                "Nour Gharbi", "Climatisation", 55,
                "+21600000005", "expert5@example.com",
                36.805, 10.160, true, R.drawable.clim));

        // 6 - Ysalla7 les machines a cafe ama moch disponible
        liste.add(new Expert(
                "Aziz Trabelsi", "Machine à café", 40,
                "+21600000006", "expert6@example.com",
                36.808, 10.164, false, R.drawable.cafe));

        // 7 - Electricienne disponible
        liste.add(new Expert(
                "Inès Amri", "Électricité", 48,
                "+21600000007", "expert7@example.com",
                36.811, 10.168, true, R.drawable.elec));

        // 8 - Plombier moch disponible w soumou fou9 50 DT
        liste.add(new Expert(
                "Yassine Hedi", "Plomberie", 60,
                "+21600000008", "expert8@example.com",
                36.814, 10.172, false, R.drawable.eau));

        // 9 - Technicienne telecom disponible
        liste.add(new Expert(
                "Rim Jaziri", "Télécom", 35,
                "+21600000009", "expert9@example.com",
                36.817, 10.176, true, R.drawable.tel));

        // 10 - Serrurier disponible
        liste.add(new Expert(
                "Malek Kallel", "Serrurerie", 55,
                "+21600000010", "expert10@example.com",
                36.820, 10.180, true, R.drawable.cle));

        // 11 - Tsalla7 les machines a cafe
        liste.add(new Expert(
                "Salma Mejri", "Machine à café", 50,
                "+21600000011", "expert11@example.com",
                36.823, 10.184, true, R.drawable.cafe));

        // 12 - Technicien climatisation disponible
        liste.add(new Expert(
                "Hatem Dridi", "Climatisation", 80,
                "+21600000012", "expert12@example.com",
                36.826, 10.188, true, R.drawable.clim));

        // Nraj3ou liste kemla bech nesta3mlouha fel MainActivity
        return liste;
    }
}