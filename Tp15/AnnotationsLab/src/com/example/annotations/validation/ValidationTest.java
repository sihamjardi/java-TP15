package com.example.annotations.validation;

import java.util.List;

public class ValidationTest {
    public static void main(String[] args) {
        Utilisateur valide = new Utilisateur("John Doe", "john.doe@example.com", 30);
        List<String> erreursValide = Validateur.valider(valide);
        System.out.println("Validation utilisateur valide: " + (erreursValide.isEmpty() ? "OK" : erreursValide));

        Utilisateur invalide = new Utilisateur("Jo", null, 15);
        List<String> erreursInvalide = Validateur.valider(invalide);
        System.out.println("Validation utilisateur invalide: " + erreursInvalide);
    }
}
