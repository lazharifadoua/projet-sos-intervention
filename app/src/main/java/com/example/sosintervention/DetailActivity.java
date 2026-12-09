package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// l'activité ethenya : fiche mta3 l'expert elli 5tarneh
public class DetailActivity extends AppCompatActivity {

    // les données elli jeyin men MainActivity
    private String nom;
    private String specialite;
    private double tarif;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean disponible;
    private int icone;
    private int position;
    private int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1) na9raw les données  2) nwarriwhom  3) n7adhrou les boutons
        recupererDonnees();
        afficherExpert();
        preparerBoutons();
    }

    // na9raw les extras mel Intent b nafs les clés elli b3athna bihom
    private void recupererDonnees() {
        Intent i = getIntent();
        nom = i.getStringExtra(Cles.NOM);
        specialite = i.getStringExtra(Cles.SPECIALITE);
        tarif = i.getDoubleExtra(Cles.TARIF, 0);
        telephone = i.getStringExtra(Cles.TELEPHONE);
        email = i.getStringExtra(Cles.EMAIL);
        latitude = i.getDoubleExtra(Cles.LATITUDE, 0);
        longitude = i.getDoubleExtra(Cles.LONGITUDE, 0);
        disponible = i.getBooleanExtra(Cles.DISPONIBLE, false);
        icone = i.getIntExtra(Cles.ICONE, 0);
        position = i.getIntExtra(Cles.POSITION, 0);
        total = i.getIntExtra(Cles.TOTAL, 0);
    }

    // n7ottou les données fi west les vues
    private void afficherExpert() {
        TextView tvRang = findViewById(R.id.tvRang);
        ImageView imgIcone = findViewById(R.id.imgDetailIcone);
        TextView tvNom = findViewById(R.id.tvDetailNom);
        TextView tvSpecialite = findViewById(R.id.tvDetailSpecialite);
        TextView tvDisponible = findViewById(R.id.tvDetailDisponible);
        TextView tvTarif = findViewById(R.id.tvDetailTarif);
        TextView tvTelephone = findViewById(R.id.tvDetailTelephone);
        TextView tvEmail = findViewById(R.id.tvDetailEmail);
        TextView tvPosition = findViewById(R.id.tvDetailPosition);

        // position tabda men 0, 3lech nzidou 1 : position 3 = Intervenant n°4
        tvRang.setText(getString(R.string.rang, position + 1, total));
        imgIcone.setImageResource(icone);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText(getString(R.string.label_tarif, Expert.formaterTarif(tarif)));
        tvTelephone.setText(getString(R.string.label_telephone, telephone));
        tvEmail.setText(getString(R.string.label_email, email));
        tvPosition.setText(getString(R.string.label_position,
                String.valueOf(latitude), String.valueOf(longitude)));

        // akhdher ken disponible, a7mer ken le
        if (disponible) {
            tvDisponible.setText(R.string.disponible);
            tvDisponible.setTextColor(getColor(R.color.vert));
        } else {
            tvDisponible.setText(R.string.indisponible);
            tvDisponible.setTextColor(getColor(R.color.rouge));
        }
    }

    // n7ottou listener 3la kol bouton
    private void preparerBoutons() {
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);
        Button btnRetour = findViewById(R.id.btnRetour);

        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appeler();
            }
        });

        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                localiser();
            }
        });

        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                demanderDevis();
            }
        });

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // finish() tsakker l'activité hedhi w narj3ou lel liste
                finish();
            }
        });
    }

    // bouton 1 : n7ellou téléphone w nomrou maktoub
    // ACTION_DIAL ma tkallamch wa7adha, donc ma test7a9ch permission
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));

        // nthabtou elli famma application tnajem t7ell l'intent 9bal startActivity
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.erreur_appel, Toast.LENGTH_LONG).show();
        }
    }

    // bouton 2 : n7ellou l carte fel blasa mta3 l'expert
    private void localiser() {
        // ?q= t7ott repère fel carte w m3ah esm l'expert
        // Uri.encode() tbaddel les espaces w les accents bech l'adresse tkoun s7i7a
        String coordonnees = latitude + "," + longitude;
        String adresse = "geo:" + coordonnees + "?q=" + coordonnees
                + "(" + Uri.encode(nom) + ")";
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(adresse));

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.erreur_carte, Toast.LENGTH_LONG).show();
        }
    }

    // bouton 3 : n7ellou l'email w kol chay maktoub
    private void demanderDevis() {
        String objet = getString(R.string.devis_objet, specialite);
        // l message youfa b esm w la9ab étudiant (signature)
        String message = getString(R.string.devis_message, nom, specialite,
                getString(R.string.signature));

        // n7ottou l'objet w l message fi west l'URI, mouch b putExtra,
        // 5ater les clés mta3 putExtra el kol lezem yabdew bel les initiales
        String adresse = "mailto:" + email
                + "?subject=" + Uri.encode(objet)
                + "&body=" + Uri.encode(message);
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse(adresse));

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.erreur_email, Toast.LENGTH_LONG).show();
        }
    }
}
