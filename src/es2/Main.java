package es2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        eseguiConInteri(scanner);
        System.out.println();
        eseguiConDouble(scanner);

        scanner.close();
    }

    public static void eseguiConInteri(Scanner scanner) {
        System.out.println("ESERCIZIO 2 - PARTE CON INTERI");

        try {
            // leggo i km e i litri come int.
            System.out.print("Inserisci i km percorsi (int): ");
            int km = Integer.parseInt(scanner.nextLine());

            System.out.print("Inserisci i litri consumati (int): ");
            int litri = Integer.parseInt(scanner.nextLine());

            int kmPerLitro = km / litri;
            System.out.println("Km/l con int: " + kmPerLitro);
        } catch (ArithmeticException e) {
            // gestisco la divisione per zero con int.
            System.out.println("Errore: non posso dividere per 0 con gli interi.");
        } catch (NumberFormatException e) {
            // gestisco l'input non valido.
            System.out.println("Errore: devo inserire numeri interi validi.");
        }
    }

    public static void eseguiConDouble(Scanner scanner) {
        System.out.println("ESERCIZIO 2 - PARTE CON DOUBLE");

        try {
            // rifaccio il calcolo usando i double.
            System.out.print("Inserisci i km percorsi (double): ");
            double km = Double.parseDouble(scanner.nextLine());

            System.out.print("Inserisci i litri consumati (double): ");
            double litri = Double.parseDouble(scanner.nextLine());

            if (litri == 0) {
                throw new ArithmeticException("Divisione per zero");
            }

            double kmPerLitro = km / litri;
            System.out.println("Km/l con double: " + kmPerLitro);
        } catch (ArithmeticException e) {
            // gestisco il caso del divisore uguale a zero.
            System.out.println("Errore: non posso usare 0 come divisore con i double.");
        } catch (NumberFormatException e) {
            // gestisco l'input non valido.
            System.out.println("Errore: devo inserire numeri validi.");
        }
    }
}