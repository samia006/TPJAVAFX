package models;

public class ManutARisque extends Manutentionnaire implements ARisque {
    public ManutARisque(int id, String nom, int age, String dateEntree, int nbHeures) {
        super(id, nom, age, dateEntree, nbHeures);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + PRIME_RISQUE;
    }
}