package ch.hftm.in253;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Schaltjahrberechnung");
        System.out.println("====================");

        Scanner sc = new Scanner(System.in);
        System.out.print("Bitte eine Jahreszahl eingeben: ");
        int jahr = sc.nextInt();

        if (jahr % 4 != 0) {
            System.out.println(jahr + " ist kein Schaltjahr weil: Ihre Eingabe ist nicht durch 4 teilbar");
        } else if (jahr % 100 == 0) {
            System.out.println(jahr + " ist kein Schaltjahr weil: Es handelt sich um ein Jahrhundert");
        } else {
            System.out.println(jahr + " ist ein Schaltjahr");
        }
    }
}