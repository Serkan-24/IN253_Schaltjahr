package ch.hftm.in253;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        System.out.println("Schaltjahrberechnung");
        System.out.println("====================");

        Scanner sc = new Scanner(System.in);

        System.out.print("Bitte eine Jahreszahl eingeben: ");
        int jahr = sc.nextInt();

        boolean schaltjahr = (jahr % 4 == 0 && jahr % 100 != 0) || (jahr % 400 == 0);

        if (schaltjahr) {
            System.out.println(jahr + " ist ein Schaltjahr");
        } else {
            System.out.println(jahr + " ist kein Schaltjahr");
        }

        sc.close();
    }
}