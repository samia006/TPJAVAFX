package models;

public class ProdARisque extends Producteur implements ARisque {
    public ProdARisque(int id, String nom, int age, String dateEntree, int unite) {
        super(id, nom, age, dateEntree, unite);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + PRIME_RISQUE;
    }
}