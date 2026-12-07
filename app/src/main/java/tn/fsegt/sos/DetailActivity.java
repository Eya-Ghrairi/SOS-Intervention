package tn.fsegt.sos;

import android.app.Activity;
import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

public class DetailActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_detail);
        Intent i = getIntent();
        Expert e = Passage.lire(i);
        int rang = 1 + i.getIntExtra(Passage.P+"POSITION",0);
        int total = i.getIntExtra(Passage.P+"TOTAL",0);
        ((TextView)findViewById(R.id.rang)).setText("Intervenant n°"+rang+" sur "+total);
        ((ImageView)findViewById(R.id.icone)).setImageResource(e.iconeResId);
        ((TextView)findViewById(R.id.nom)).setText(e.nom);
        ((TextView)findViewById(R.id.profil)).setText(e.specialite+"  •  "+e.prix()
                +"\n"+(e.estDisponible ? "Disponible" : "Indisponible")
                +"\n\nTéléphone   "+e.telephone+"\n"+e.email
                +"\nGPS   "+e.latitude+", "+e.longitude);
        findViewById(R.id.retour).setOnClickListener(v -> finish());
        // N7ellou el clavier, el utilisateur houwa elli y3ayet.
        findViewById(R.id.appel).setOnClickListener(v -> ouvrir(
                new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel",e.telephone,null)),
                "Aucun composeur téléphonique disponible."));
        findViewById(R.id.carte).setOnClickListener(v -> {
            String gps = e.latitude+","+e.longitude;
            ouvrir(new Intent(Intent.ACTION_VIEW, Uri.parse("geo:"+gps+"?q="+gps)),
                    "Aucune application de cartographie disponible.");
        });
        findViewById(R.id.devis).setOnClickListener(v -> {
            String sujet = "Demande de devis - "+e.specialite;
            String corps = "Bonjour "+e.nom+",\n\nPourriez-vous me proposer un devis pour une intervention en "
                    +e.specialite+" et préciser vos disponibilités ?\n\nMerci,\n"+Passage.SIGNATURE;
            // N7ottou el signature fi e5er el message w nencodiw les accents.
            Uri mail = Uri.parse("mailto:"+e.email+"?subject="+Uri.encode(sujet)+"&body="+Uri.encode(corps));
            ouvrir(new Intent(Intent.ACTION_SENDTO,mail), "Aucune application e-mail disponible.");
        });
    }

    private void ouvrir(Intent intent, String erreur) {
        // Nethabtou 9bal ma n7ellou ay application o5ra.
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
                return;
            } catch (ActivityNotFoundException | SecurityException ex) {
                erreur = "Ouverture impossible. Vérifiez les applications installées.";
            }
        }
        Toast.makeText(this, erreur, Toast.LENGTH_LONG).show();
    }
}
