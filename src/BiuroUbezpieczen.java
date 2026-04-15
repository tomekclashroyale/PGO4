import java.util.ArrayList;
public class BiuroUbezpieczen {
    private String nazwa;
    private ArrayList<Polisa> polisy;
    public BiuroUbezpieczen(String nazwa) {
        this.nazwa = nazwa;
        this.polisy = new ArrayList<>();
    }

    public void dodajPolise(Polisa p) {
        polisy.add(p);
    }

    public void wypiszRaport() {
        System.out.println("--- RAPORT BIURA: " + nazwa.toUpperCase() + " ---");
        for (Polisa p : polisy) {
            System.out.println(p.toString());
        }
        System.out.println("------------------------------------------");
    }

    public double policzLacznaSkladke() {
        double suma = 0;
        for (Polisa p : polisy) suma += p.obliczSkladkeKoncowa();
        return suma;

    }

    public void wypiszTanszeNiz(double prog) {
        System.out.println("Polisy ze składką poniżej " + prog + " zł:");
        for (Polisa p : polisy) {
            if (p.obliczSkladkeKoncowa() < prog) {
                System.out.println(" - " + p.getKlient() + " (" + p.getNumerPolisy() + ")");
            }
        }
    }

    public int policzPolisyWysokiegoRyzyka() {
        int licznik = 0;
        for (Polisa p : polisy) {
            if (p.pobierzPodsumowanieRyzyka().equals("WYSOKIE")) licznik++;
        }
        return licznik;
    }

}

