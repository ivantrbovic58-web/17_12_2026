
import java.util.Scanner;


//Napišite program u Javi koji će učitati niz znakova (string) sa standardnog ulaza i okrenuti redoslijed riječi u unesenom stringu.
// Prikazati transformirani string s obrnutim redoslijedom riječi.
// - Primjer ulaza: Dobar dan svima
//- Primjer izlaza: svima dan Dobar

public class Zadatak1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesite tekst: ");
        String ulaz = sc.nextLine();

        // sprema unos u varijablu ulaz tipa string

        String[] riječi = ulaz.split("\\s+");

        //  iz varijable unos uklanja razmak(e) te sprema svaku pojedinu riječ u polje riječi

        String rezultat = "";

        // prazan string u koji slažemo unos po obrnutom redoslijedu

        for (int i = riječi.length - 1; i >= 0; i--) {
            rezultat = rezultat + riječi[i];

            // if petlja se vrti unatrag dok je i >=0, a smanjuje i za 1 nakon svakog kruga

            if (i > 0) {
                rezultat = rezultat + " ";

             // if petlja dodaje razmak iza svake riječi osim ako je zadnja!

            }
        }

        System.out.println(rezultat);
        sc.close();
    }
}


