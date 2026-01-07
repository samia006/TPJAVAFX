package models;

public abstract class Employe {
    protected int id;
    protected String nom;
    protected int age;
    protected String dateEntree;

    public Employe(int id, String nom, int age, String dateEntree) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
    }

    public abstract double calculerSalaire();

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public String getDateEntree() {
        return dateEntree;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDateEntree(String dateEntree) {
        this.dateEntree = dateEntree;
    }

    @Override
    public String toString() {
        return String.format("%d - %s (%d ans, entré le %s)",
                id, nom, age, dateEntree);
    }
}