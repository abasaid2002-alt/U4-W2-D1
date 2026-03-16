package es3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // creo un conto corrente e un conto online.
        ContoCorrente contoCorrente = new ContoCorrente("Mario Rossi", 100.0);
        ContoOnLine contoOnLine = new ContoOnLine("Anna Verdi", 200.0, 50.0);

        boolean continua = true;

        while (continua) {
            try {
                System.out.println("Scegli il conto:");
                System.out.println("1 - Conto Corrente");
                System.out.println("2 - Conto OnLine");
                System.out.println("0 - Esci");
                String scelta = scanner.nextLine();

                if (scelta.equals("0")) {
                    continua = false;
                    System.out.println("Uscita dall'esercizio 3.");
                } else {
                    System.out.print("Inserisci l'importo da prelevare: ");
                    double importo = Double.parseDouble(scanner.nextLine());

                    if (scelta.equals("1")) {
                        // provo il prelievo sul conto corrente.
                        contoCorrente.preleva(importo);
                        System.out.println("Saldo conto corrente: " + contoCorrente.restituisciSaldo());
                        System.out.println("Movimenti conto corrente: " + contoCorrente.getnMovimenti());
                    } else if (scelta.equals("2")) {
                        // provo il prelievo sul conto online.
                        contoOnLine.preleva(importo);
                        contoOnLine.stampaStato();
                    } else {
                        System.out.println("Scelta non valida.");
                    }
                }
            } catch (BancaException e) {
                // gestisco l'eccezione personalizzata.
                System.out.println("Errore banca: " + e.getMessage());
            } catch (NumberFormatException e) {
                // gestisco l'input non numerico.
                System.out.println("Errore: devo inserire un numero valido.");
            }
        }

        scanner.close();
    }
}