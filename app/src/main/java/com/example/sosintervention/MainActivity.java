package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// l'activité loula : l'annuaire mta3 les experts
public class MainActivity extends AppCompatActivity {

    // liste kemla : fiha les experts el kol w ma tetbaddelch
    private ArrayList<Expert> tousLesExperts;

    // l'adapter nasn3ouh marra wa7da bark fi onCreate()
    private ExpertAdapter adapter;

    private TextView tvCompteur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1) njibou les vues mel layout
        CheckBox cbDisponibles = findViewById(R.id.cbDisponibles);
        ListView listeExperts = findViewById(R.id.listeExperts);
        tvCompteur = findViewById(R.id.tvCompteur);

        // 2) n3abbiw liste mta3 les experts
        tousLesExperts = chargerExperts();

        // 3) na3tiw lel adapter copie mel liste (new ArrayList), mouch liste bidha
        // 5ater adapter.clear() tfarregh liste mta3 l'adapter, w ma n7ebbouch nfarghou l'asleya
        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        listeExperts.setAdapter(adapter);
        afficherCompteur();

        // 4) ki l'utilisateur ycochi wala ydécochi l filtre
        cbDisponibles.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                filtrer(isChecked);
            }
        });

        // 5) ki l'utilisateur yenzel 3la ligne
        listeExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ouvrirDetail(position);
            }
        });
    }

    // tbaddel les données fi nafs l'adapter, bla ma nasn3ou adapter jdid
    private void filtrer(boolean seulementDisponibles) {
        // 1) nfarghou l'adapter
        adapter.clear();

        // 2) nzidou les experts elli lezem yodhhrou
        for (Expert expert : tousLesExperts) {
            if (!seulementDisponibles || expert.isEstDisponible()) {
                adapter.add(expert);
            }
        }

        // 3) n9oulou lel ListView elli les données tbaddlou
        adapter.notifyDataSetChanged();
        afficherCompteur();
    }

    // twarri 9addech men expert fel liste
    private void afficherCompteur() {
        tvCompteur.setText(getString(R.string.compteur, adapter.getCount()));
    }

    // t7ell DetailActivity b Intent explicite w tab3ath les données el kol
    private void ouvrirDetail(int position) {
        // njibou l'expert mel adapter mouch men tousLesExperts,
        // 5ater ki l filtre ye5dem les positions yetbaddlou
        Expert expert = adapter.getItem(position);

        Intent i = new Intent(MainActivity.this, DetailActivity.class);
        i.putExtra(Cles.NOM, expert.getNom());
        i.putExtra(Cles.SPECIALITE, expert.getSpecialite());
        i.putExtra(Cles.TARIF, expert.getTarifHoraire());
        i.putExtra(Cles.TELEPHONE, expert.getTelephone());
        i.putExtra(Cles.EMAIL, expert.getEmail());
        i.putExtra(Cles.LATITUDE, expert.getLatitude());
        i.putExtra(Cles.LONGITUDE, expert.getLongitude());
        i.putExtra(Cles.DISPONIBLE, expert.isEstDisponible());
        i.putExtra(Cles.ICONE, expert.getIconeResId());
        // position w total mta3 liste elli dhahra taw
        i.putExtra(Cles.POSITION, position);
        i.putExtra(Cles.TOTAL, adapter.getCount());
        startActivity(i);
    }

    // tasna3 liste fiha 12 experts (les noms, les numéros w les emails mouch 7a9i9iyin)
    private ArrayList<Expert> chargerExperts() {
        ArrayList<Expert> experts = new ArrayList<>();

        experts.add(new Expert("Ahmed Ben Salah", "Plombier", 45,
                "+21600000001", "ahmed@example.com", 36.8065, 10.1815,
                true, R.drawable.ic_plombier));

        // mouch disponible w 60 > 50 : ligne grise w tarif mchattab
        experts.add(new Expert("Sami Trabelsi", "Électricien", 60,
                "+21600000002", "sami@example.com", 36.8625, 10.1956,
                false, R.drawable.ic_electricien));

        // disponible w 70 > 50 : style 3adi
        experts.add(new Expert("Karim Jaziri", "Serrurier", 70,
                "+21600000003", "karim@example.com", 36.8782, 10.3247,
                true, R.drawable.ic_serrurier));

        // mouch disponible ama 40 < 50 : style 3adi
        experts.add(new Expert("Leila Mansour", "Réparateur de machine à café", 40,
                "+21600000004", "leila@example.com", 36.8992, 10.1897,
                false, R.drawable.ic_cafe));

        experts.add(new Expert("Nizar Gharbi", "Réparateur Télécom", 55,
                "+21600000005", "nizar@example.com", 36.8381, 10.2417,
                true, R.drawable.ic_telecom));

        // mouch disponible w 50 bidhabt : style 3adi, 5ater lezem akther men 50
        experts.add(new Expert("Mourad Chebbi", "Technicien climatisation", 50,
                "+21600000006", "mourad@example.com", 36.7538, 10.2219,
                false, R.drawable.ic_climatisation));

        experts.add(new Expert("Sonia Ayari", "Réparateur électroménager", 37.5,
                "+21600000007", "sonia@example.com", 36.8093, 10.0863,
                true, R.drawable.ic_electromenager));

        // mouch disponible w 80 > 50 : ligne grise w tarif mchattab
        experts.add(new Expert("Walid Hamdi", "Vitrier", 80,
                "+21600000008", "walid@example.com", 36.8333, 10.1500,
                false, R.drawable.ic_vitrier));

        experts.add(new Expert("Ines Bouzid", "Peintre", 35,
                "+21600000009", "ines@example.com", 36.8500, 10.2700,
                true, R.drawable.ic_peintre));

        experts.add(new Expert("Hatem Mejri", "Plombier", 48,
                "+21600000010", "hatem@example.com", 36.7680, 10.2750,
                true, R.drawable.ic_plombier));

        // mouch disponible w 50.5 > 50 : ligne grise w tarif mchattab
        experts.add(new Expert("Rim Khelifi", "Électricien", 50.5,
                "+21600000011", "rim@example.com", 36.8189, 10.1658,
                false, R.drawable.ic_electricien));

        experts.add(new Expert("Fares Dridi", "Serrurier", 42,
                "+21600000012", "fares@example.com", 36.7900, 10.1800,
                true, R.drawable.ic_serrurier));

        return experts;
    }
}
