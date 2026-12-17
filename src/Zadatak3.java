import java.util.Scanner;

public class Zadatak3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite OIB: ");
        String oib = sc.nextLine();

        if (oib.length() != 11) {
            System.out.println("OIB nije valjan: mora imati točno 11 znamenki.");
            sc.close();
            return;
            //provjera ima li OIB 11 znamenki
        }

        int ostatak = 10;

        for (int i = 0; i < 10; i++) {
            int znamenka = oib.charAt(i) - '0';
            // Petlja prolazi kroz prvih 10 znamenki; jedanaesta znamenka je kontrolna i ne ulazi u izračun
            // pretvara znak u stvarni broj

            int zbroj = ostatak + znamenka;
            // trenutna znamenka se zbraja s prethodnim ostatkom

            int medjuostatak = zbroj % 10;
            // ostatak pri  djeljenju s 10
            if (medjuostatak == 0) {
                medjuostatak = 10;
            }
            //ako je ostatak 0 zamjenju je se brojem 10

            ostatak = (medjuostatak * 2) % 11;
        }
        // međuostatak se množi  sa 2 i uzima se ostatak pri djeljenju s 11

        int kontrolna = 11 - ostatak;
        if (kontrolna == 10) {
            kontrolna = 0;
        }
        // kontrolna znamenka je razlika između 11 i ostatka
        // te ako je ostatak bio 1, razlika je 10 pa se kontrolna znamenka postavlja na nulu

        int uneseneKontrolna = oib.charAt(10) - '0';
        // pretvara 11. znamenku u broj

        if (kontrolna == uneseneKontrolna) {
            System.out.println("OIB je valjan.");
        } else {
            System.out.println("OIB nije valjan. Očekivana kontrolna znamenka: " + kontrolna);
        }
        // uspoređuje kontrolnu znamenku s unesenomn i ako se podsudaraju; OIB je valjan,
        // a inače se ispisuje koja bi znamenka trebala biti

        sc.close();

    }
}
