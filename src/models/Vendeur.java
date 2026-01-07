package models;

public class Vendeur extends Employe {
    private double chiffreAffaire;

    public Vendeur(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    @Override
    public double calculerSalaire() {
        return 0.2 * chiffreAffaire + 4000;
    }

    public double getChiffreAffaire() {
        return chiffreAffaire;
    }

    public void setChiffreAffaire(double chiffreAffaire) {
        this.chiffreAffaire = chiffreAffaire;
    }
}