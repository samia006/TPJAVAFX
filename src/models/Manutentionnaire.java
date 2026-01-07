package models;

public class Manutentionnaire extends Employe {
    private int nbHeures;

    public Manutentionnaire(int id, String nom, int age, String dateEntree, int nbHeures) {
        super(id, nom, age, dateEntree);
        this.nbHeures = nbHeures;
    }

    @Override
    public double calculerSalaire() {
        return nbHeures * 65;
    }

    public int getHeuresTravaillees() {
        return nbHeures;
    }

    public void setHeuresTravaillees(int nbHeures) {
        this.nbHeures = nbHeures;
    }
}