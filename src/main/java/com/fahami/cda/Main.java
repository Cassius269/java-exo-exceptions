package com.fahami.cda;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Exo1 - Manipulation de tableaux et gestion d'IndexOutOfBoundsException
        int[] numbers = new int[5];
       
        String choiceIndex = IO.readln("Saisir l'index : ");
                    String choiceValue = IO.readln("Saisir valeur : ");

        try{
            numbers[Integer.parseInt(choiceIndex)] = Integer.parseInt(choiceValue);
        }catch(ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }catch(NumberFormatException e){
            e.printStackTrace();
        }
        finally{
            for (int number : numbers) {
                IO.println(number);
            }
        }


    }
}