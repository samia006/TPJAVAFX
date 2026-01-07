package models;

public class Producteur extends Employe {
    private int unite;

    public Producteur(int id, String nom, int age, String dateEntree, int unite) {
        super(id, nom, age, dateEntree);
        this.unite = unite;
    }

    @Override
    public double calculerSalaire() {
        return unite * 5;
    }

    public int getNombreUnites() {
        return unite;
    }

    public void setNombreUnites(int unite) {
        this.unite = unite;
    }
}