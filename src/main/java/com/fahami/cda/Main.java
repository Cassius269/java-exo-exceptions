package com.fahami.cda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.fahami.cda.exception.EmptyCollectionException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Exercice 2 - Lecture de colelction et gestion de NullPointerException avec try-with-ressources
        List<Integer> numbers = new ArrayList<>();
        
        // Simuler une erreur avec une liste vide
        try {
            IO.println(getMax(numbers));
        }catch(EmptyCollectionException e){
            e.printStackTrace();
        }

        // Simuler un comportement normal avec une liste avec des nombres
        numbers.add(2);
        numbers.add(6);

        try {
            IO.println(getMax(numbers));
        } catch (EmptyCollectionException e) {
            e.printStackTrace();
        }


    }

    public static Integer getMax(List<Integer> liste) throws EmptyCollectionException {
        if (liste.size() == 0) {
            throw new EmptyCollectionException("Liste vide");
        }
        Integer max = Collections.max(liste);
        return max;
    }

}