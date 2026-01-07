package models;

public class Representant extends Employe {
    private double chiffreAffaire;

    public Representant(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    @Override
    public double calculerSalaire() {
        return 0.2 * chiffreAffaire + 8000;
    }

    public double getChiffreAffaire() {
        return chiffreAffaire;
    }

    public void setChiffreAffaire(double chiffreAffaire) {
        this.chiffreAffaire = chiffreAffaire;
    }
}