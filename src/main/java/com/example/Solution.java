package com.example;

public class Solution {
    public static void task01() {
        String numStr = "35a";
        try {
            int num = Integer.parseInt(numStr);    
        } catch (NumberFormatException e) {
            System.err.println("Hiba! A szám formátuma nem megfelelő!");
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        
    }
    
    public static void task02() {
        Cal cal = new Cal();
        try {
            cal.input();    
        } catch (WrongNumberException e) {
            System.err.println(e.getMessage());
        }
        
    }

    public static void task03() {
        Cal cal = new Cal();
        try {
            cal.input();
            System.out.println("Ok"); 
        } catch (WrongNumberException e) {
            System.err.println(e.getMessage());
        }finally {
            System.out.println("vége");
        }      
    }

    public static void task04() {
        throw new UnsupportedOperationException();
    }
    public static void task05() {
        Employee dani = new Employee();
        dani.name = "Prima Dániel";
        System.out.println(dani.name);

        Engineer kari = new Engineer();
        kari.diploma = "12345AB";
        kari.name = "Csupasz Károly";
        System.out.println(kari.name);
    }
}
