package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.*;

public class Validateur {
    
    public static List<String> valider(Object obj) {
        List<String> erreurs = new ArrayList<>();
        Class<?> clazz = obj.getClass();
        
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            
            try {
                Object valeur = field.get(obj);
                
                // @NotNull
                if (field.isAnnotationPresent(NotNull.class) && valeur == null) {
                    erreurs.add(field.getName() + ": " + field.getAnnotation(NotNull.class).message());
                }
                
                // @Length
                if (field.isAnnotationPresent(Length.class) && valeur != null) {
                    Length ann = field.getAnnotation(Length.class);
                    String str = (String) valeur;
                    if (str.length() < ann.min() || str.length() > ann.max()) {
                        erreurs.add(field.getName() + ": " +
                                ann.message().replace("{min}", ""+ann.min()).replace("{max}", ""+ann.max()));
                    }
                }
                
                // @Range
                if (field.isAnnotationPresent(Range.class) && valeur != null) {
                    Range ann = field.getAnnotation(Range.class);
                    int val = (int) valeur;
                    if (val < ann.min() || val > ann.max()) {
                        erreurs.add(field.getName() + ": " +
                                ann.message().replace("{min}", ""+ann.min()).replace("{max}", ""+ann.max()));
                    }
                }
                
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return erreurs;
    }
}
