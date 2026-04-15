//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        BiuroUbezpieczen biuro = new BiuroUbezpieczen("Super Polisa");
        Polisa p1 = new Polisa("OC/001", "Jan Kowalski", 400, 1, 25000, true, true);
        Polisa p2 = new Polisa("OC/002", "Anna Nowak", 500, 4, 75000, false, false);
        Polisa p3 = new Polisa("OC/003", "Piotr Wiśniewski", 450, 5, 120000, true, true);

        Polisa p1Kopia = new Polisa("OC/001", "Jan Kowalski Duplikat", 400, 1, 25000, true, true);
        biuro.dodajPolise(p1);
        biuro.dodajPolise(p2);
        biuro.dodajPolise(p3);

        System.out.println("Czy p1 i p1Kopia to to samo (po numerze)? " + p1.equals(p1Kopia));
        System.out.println("Reprezentacja p2: " + p2);
        System.out.println();

        biuro.wypiszRaport();
        System.out.println("Łączna wartość portfela: " + biuro.policzLacznaSkladke() + " zł");
        System.out.println("Liczba polis wysokiego ryzyka: " + biuro.policzPolisyWysokiegoRyzyka());
        System.out.println("Całkowita liczba obiektów Polisa w systemie: " + Polisa.pobierzLiczbeUtworzonychPolis());
        System.out.println();
        System.out.println("PROGNOZA ODNOWIEŃ NA KOLEJNY ROK:");
        System.out.printf("%-15s | %-10s | %-15s%n", "Klient", "Obecna", "Nowa Propozycja");
        for (Polisa p : new Polisa[]{p1, p2, p3}) {
            System.out.printf("%-15s | %-10.2f | %-15.2f%n",
                    p.getKlient(), p.obliczSkladkeKoncowa(), p.obliczSkladkeOdnowieniowa());
        }
        System.out.println();
        biuro.wypiszTanszeNiz(800.0);
    }

}
