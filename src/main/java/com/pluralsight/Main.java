package com.pluralsight;

import java.util.*;

public class Main {
    static boolean wantsSandwitch = true;

    static double regular = 5.45;
    static double large = 8.95;

    static double studentDiscount = 0.10;
    static double seniorDiscount = 0.20;
    static double total = 0;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (wantsSandwitch){
            System.out.println("What size sandwich would you like? | 1:Regular or 2:Large |");
            int size = scanner.nextInt();
                if (size == 1){
                    total = total + regular;
                } else if (size == 2) {
                    total  = total + large;
                }
                else{
                System.out.println("Please order something!");

                return;
                }

            System.out.println("Would you like that loaded? Yes or no?");
                String loaded = scanner.next();

                String lowerLoad = loaded.toLowerCase();
                if(lowerLoad.equals("yes") && size == 1){
                    total = total + 1.00;
                }
                else if(lowerLoad.equals("yes") && size == 2){
                    total = total + 1.75;
                }else{
                System.out.println("Okay.");
                }


            System.out.println("How old are you?");
                int age = scanner.nextInt();
                if (age <= 17){
                    total = total - (total * studentDiscount);
                } else if (age >= 65 ) {
                    total = total - (total * seniorDiscount);

                }
                else{
                    total = total + 0;

            }
            System.out.println("Your total price is: $" + String.format("%.2f",total));


        }
        else {
            System.out.println("Get ot my shop!");
        }










    }
}
