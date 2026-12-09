package com.example.sosintervention;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

// l'adapter houwa l wasit bin les données (ArrayList) w l'affichage (ListView)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, R.layout.item_expert, experts);
    }

    // ListView t3ayet l getView() l kol ligne bech todhher fel écran
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 1) ken famma ligne 9dima n3awdou nesta3mlouha, w ken ma fammech nasn3ou wa7da jdida
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 2) njibou l'expert elli fel position hedhi
        Expert expert = getItem(position);

        // 3) njibou les vues mta3 l ligne
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // 4) n3abbiw les vues bel ma3loumet
        imgIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(Expert.formaterTarif(expert.getTarifHoraire()));

        // 5) pastille : khadhra ken disponible, 7amra ken le
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // 6) ken l'expert mouch disponible W tarif akther men 50 DT (50 bidhabt ma ted5olch)
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            // l fond gris clair w tarif a7mer w mchattab
            convertView.setBackgroundColor(getContext().getColor(R.color.gris_clair));
            tvTarif.setTextColor(getContext().getColor(R.color.rouge));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 7) lezem nraj3ou style l 3adi, 5ater l ligne tnajem tkoun mesta3mla 9bal
            // w to93od grise w mchattba b ghalta ki nscrolliw
            convertView.setBackgroundColor(getContext().getColor(R.color.blanc));
            tvTarif.setTextColor(getContext().getColor(R.color.texte));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        // 8) nraj3ou l ligne 7adhra lel ListView
        return convertView;
    }
}
