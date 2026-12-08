package tn.fsegt.sos;

import android.content.Context;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import java.util.ArrayList;

// Membre B - Rezgui Malak A02
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // Houni n3adiw liste mta3 les experts lel adapter
    public ExpertAdapter(Context context, ArrayList<Expert> data) {
        super(context, 0, data);
    }

    @Override
    public View getView(int position, View row, ViewGroup parent) {

        // Ken el ligne mazel ma t3amletch, n7adhrouha
        if (row == null) {
            row = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // Njibou el expert 7asb el position mte3ou
        Expert e = getItem(position);

        if (e == null) {
            return row;
        }

        // Nwarriw el icone, esm el expert w el specialite
        ((ImageView) row.findViewById(R.id.icone))
                .setImageResource(e.iconeResId);

        ((TextView) row.findViewById(R.id.nom))
                .setText(e.nom);

        ((TextView) row.findViewById(R.id.metier))
                .setText(e.specialite);

        // Nbadlou loun el etat 7asb disponibilite
        TextView etat = row.findViewById(R.id.etat);

        etat.setText(e.estDisponible
                ? "● Disponible"
                : "● Indisponible");

        etat.setTextColor(Color.parseColor(
                e.estDisponible ? "#007451" : "#B42332"));

        // Nwarriw soum el expert fel se3a
        TextView prix = row.findViewById(R.id.prix);
        prix.setText(e.prix());

        // Ken el expert mouch disponible w soumou fou9 50 DT
        boolean special = !e.estDisponible && e.tarifHoraire > 50;

        // Nbadlou loun el fond w loun el prix
        row.setBackgroundColor(
                special ? 0xFFE5E7EB : Color.WHITE);

        prix.setTextColor(
                special ? 0xFFB42332 : 0xFF113349);

        // Nna7iw el prix barre 9bal ma n3awdou nesta3mlou el ligne
        int flags = prix.getPaintFlags()
                & ~Paint.STRIKE_THRU_TEXT_FLAG;

        // Nachtbou 3al prix ken el condition s7i7a
        prix.setPaintFlags(
                special ? flags | Paint.STRIKE_THRU_TEXT_FLAG : flags);

        return row;
    }
}