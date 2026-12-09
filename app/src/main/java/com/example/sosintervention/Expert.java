package com.example.sosintervention;

// hedhi l classe (Model) elli fiha l ma3loumet mta3 kol expert
public class Expert {

    // 1) les attributs
    private String nom;
    private String specialite;
    private double tarifHoraire; // b DT
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId; // l'id mta3 taswira fi drawable, mathalan R.drawable.ic_plombier

    // 2) constructeur : y3abbi les attributs el kol
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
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

    // 3) les getters : bech na9raw les attributs men barra l classe
    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isEstDisponible() {
        return estDisponible;
    }

    public int getIconeResId() {
        return iconeResId;
    }

    // 4) traja3 tarif maktoub : 45.0 twalli "45 DT/h" w 37.5 to93od "37.5 DT/h"
    // static 5ater nesta3mlouha zeda fi DetailActivity, w ghadi ma 3andnech objet Expert
    public static String formaterTarif(double tarif) {
        if (tarif == (int) tarif) {
            return (int) tarif + " DT/h";
        } else {
            return tarif + " DT/h";
        }
    }
}
