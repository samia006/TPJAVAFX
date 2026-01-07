package application;

import implementation.GestionEmployeDB;
import models.*;
import java.util.*;

public class TestConsole {
    public static void main(String[] args) {
        Employe e = new Vendeur(0, "Samia", 22, "2025-12-29", 40000);
        GestionEmployeDB.addEmployee(e, "VENDEUR", 40000, false);

        List<Employe> list = GestionEmployeDB.getAllEmployees();
        for (Employe emp : list) {
            System.out.println(emp.getNom() + " - " + emp.calculerSalaire() + " DH");
        }

        System.out.println("Salaire moyen : " + GestionEmployeDB.getAverageSalary() + " DH");
    }
}
