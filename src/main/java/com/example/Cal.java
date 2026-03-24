package com.example;

import java.util.Scanner;

public class Cal {
    int num;
    public void input() {
        System.out.print("Szám: ");
        try(Scanner sc = new Scanner(System.in) ) {
            String numStr = sc.nextLine();
            num = Integer.parseInt(numStr);
            if(num <= 0) {
                String msg = "A szám lehet 0 vagy kisebb!";
                throw new WrongNumberException(msg);
            }
        }
    }
    public void print() {}
}
