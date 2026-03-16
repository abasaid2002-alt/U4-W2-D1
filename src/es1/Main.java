package es1;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeri = new int[5];
        Random random = new Random();

        // riempio l'array con valori casuali da 1 a 10.
        for (int i = 0; i < numeri.length; i++) {
            numeri[i] = random.nextInt(10) + 1;
        }

        System.out.println("Array iniziale: " + Arrays.toString(numeri));
        System.out.println("Scrivo 0 se voglio uscire.");

        boolean continua = true;

        // leggo valore e posizione finché non inserisco 0.
        while (continua) {
            try {
                System.out.print("Inserisci un numero da mettere nell'array: ");
                int valore = Integer.parseInt(scanner.nextLine());

                if (valore == 0) {
                    continua = false;
                    System.out.println("Uscita dall'esercizio 1.");
                } else {
                    System.out.print("Inserisci la posizione da 0 a 4: ");
                    int posizione = Integer.parseInt(scanner.nextLine());

                    // cambio il valore e ristampo l'array.
                    numeri[posizione] = valore;
                    System.out.println("Nuovo array: " + Arrays.toString(numeri));
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                // gestisco l'errore sui limiti dell'array.
                System.out.println("Errore: la posizione deve essere tra 0 e 4.");
            } catch (NumberFormatException e) {
                // gestisco l'errore dell'input non numerico.
                System.out.println("Errore: devo inserire solo numeri interi.");
            }
        }

        scanner.close();
    }
}