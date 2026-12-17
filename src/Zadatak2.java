import java.util.Scanner;


// Napišite Java program koji će omogućiti korisniku unos niza (polja) cijelih brojeva.
//a. Program treba pronaći i ispisati najmanji i najveći broj u nizu.


public class Zadatak2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite duljinu niza: ");
        int n = sc.nextInt();
        // učitava cijeli broj unesen tipkovnicom i sprema ga u n

        int[] niz  = new int[n];
        // stvara polje od n cijelih brojeva

        for (int i = 0; i < n; i++) {
            System.out.println("Unesite " + (i + 1) + ". cijeli broj: ");
            niz[i] = sc.nextInt();
            // for petlja prolazi kroz sva mjesta u polju te ispisuje poruku s i+1 pozicije jer i brojač kreće od 0
            // te učita jedan cijeli broj na mjesto (i) u polju
        }

        int min = niz[0];
        int max = niz[0];
        // deklariramo prvi element niza kao najmanji i ujedno najveći

        for (int i = 1; i < n; i++) {
            if (niz[i] < min) {
                min = niz[i];
            }
            if (niz[i] > max) {
                max = niz[i];
                // for petlja kreće od drugog elementa jer smo prvi već postavili kao min i max
                // te ako je trenutni element manji od dosadašnjheg najmanjeg on postaje novi min;
                // isto vrijedi za max
            }
        }

        System.out.println("Najmanji broj: " + min);
        System.out.println("Najveći broj: " + max);

    }
}
