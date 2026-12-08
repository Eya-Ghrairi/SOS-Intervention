package tn.fsegt.sos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;

// Membre B - Rezgui Malak A02
public class MainActivity extends Activity {

    // N7adhrou liste kemla mta3 les experts
    private final ArrayList<Expert> tous = Catalogue.charger();

    // Hethi el liste elli bech todhher lel utilisateur
    private final ArrayList<Expert> visibles = new ArrayList<>();

    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        // N7ottou el interface principale
        setContentView(R.layout.activity_main);

        // Njibou el liste w el checkbox mel interface
        ListView liste = findViewById(R.id.liste);
        CheckBox filtre = findViewById(R.id.filtre);

        // Norbtou el adapter bel liste
        adapter = new ExpertAdapter(this, visibles);
        liste.setAdapter(adapter);

        // Nraj3ou 7alet el filtre ken el page t3awdet t7allet
        filtre.setChecked(state != null
                && state.getBoolean("filtre"));

        actualiser(filtre.isChecked());

        // Ki el utilisateur ybaddel el filtre n3awdou n7adhrou el liste
        filtre.setOnCheckedChangeListener(
                (v, actif) -> actualiser(actif));

        // Ki nekli kiw 3la expert nemchiw lel page mta3 details
        liste.setOnItemClickListener((parent, view, pos, id) -> {

            Expert expert = adapter.getItem(pos);

            if (expert == null) {
                return;
            }

            // N7adhrou Intent bech n7ellou DetailActivity
            Intent i = new Intent(this, DetailActivity.class);

            // N3adiw les informations w position mta3 el expert
            Passage.envoyer(i, expert, pos, adapter.getCount());

            startActivity(i);
        });
    }

    private void actualiser(boolean actif) {

        // Nfar8ou el liste elli dhahra
        visibles.clear();

        // Ken el filtre actif nwarriw ken les experts disponibles
        for (Expert e : tous) {
            if (!actif || e.estDisponible) {
                visibles.add(e);
            }
        }

        // N5alliw nafs el adapter w nbadlou ken el contenu
        adapter.notifyDataSetChanged();

        // N7asbou 9addech men expert dhaher fel liste
        TextView compteur = findViewById(R.id.compteur);

        compteur.setText(visibles.size() + " intervenants");
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {

        // N7afdhrou 7alet el filtre 9bal ma tetbaddel el page
        CheckBox filtre = findViewById(R.id.filtre);

        out.putBoolean("filtre", filtre.isChecked());

        super.onSaveInstanceState(out);
    }
}