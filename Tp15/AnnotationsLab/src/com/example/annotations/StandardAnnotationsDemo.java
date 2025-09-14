package com.example.annotations;

import java.util.ArrayList;
import java.util.List;

public class StandardAnnotationsDemo {
    
    /**
     * Méthode obsolète, à ne plus utiliser
     */
    @Deprecated(since = "1.2", forRemoval = true) // Exercice 2
    public void ancienneMethode() {
        System.out.println("Cette méthode est obsolète");
    }
    
    /**
     * Remplace la méthode toString de la classe Object
     */
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }
    
    /**
     * Méthode avec avertissement supprimé
     */
    @SuppressWarnings("unchecked")
    public List<String> getList() {
        ArrayList list = new ArrayList(); // génère normalement un warning
        return list;
    }
    
    public static void main(String[] args) {
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();
        demo.ancienneMethode();
        System.out.println(demo);
        List<String> liste = demo.getList();
        System.out.println("Liste créée: " + liste);
    }
}
