import java.util.Objects;
public class Polisa {

    private String numerPolisy;
    private String klient;
    private double skladkaBazowa;
    private int poziomRyzyka; // skala np. 1-5
    private double wartoscPojazdu;
    private boolean czyMaAlarm;
    private boolean czyBezszkodowyKlient;
    private static int liczbaUtworzonychPolis = 0;
    private static final double OPLATA_ADMINISTRACYJNA = 50.0;

    public Polisa(String numerPolisy, String klient, double skladkaBazowa, int poziomRyzyka,
                  double wartoscPojazdu, boolean czyMaAlarm, boolean czyBezszkodowyKlient) {
        this.numerPolisy = numerPolisy;
        this.klient = klient;
        this.skladkaBazowa = skladkaBazowa;
        this.poziomRyzyka = poziomRyzyka;
        this.wartoscPojazdu = wartoscPojazdu;
        this.czyMaAlarm = czyMaAlarm;
        this.czyBezszkodowyKlient = czyBezszkodowyKlient;

        liczbaUtworzonychPolis++;
    }

    public static int pobierzLiczbeUtworzonychPolis() {
        return liczbaUtworzonychPolis;
    }

    public double obliczSkladkeKoncowa() {
        double suma = skladkaBazowa + OPLATA_ADMINISTRACYJNA;
        suma += (poziomRyzyka * 120.0);
        if (wartoscPojazdu > 100000) {
            suma += 200.0;
        }
        if (czyMaAlarm) {
            suma -= 50.0;
        }
        if (czyBezszkodowyKlient) {
            suma *= 0.90;
        }
        return Math.max(suma, skladkaBazowa);
    }

    public double obliczSkladkeOdnowieniowa() {
        double obecnaSkladka = obliczSkladkeKoncowa();
        double nowaSkladka = obecnaSkladka;
        // Ryzyko
        if (poziomRyzyka == 4) nowaSkladka *= 1.10;
        else if (poziomRyzyka >= 5) nowaSkladka *= 1.20;
        // Wartość pojazdu
        if (wartoscPojazdu > 60000) nowaSkladka += 150.0;
        // Zniżki
        if (czyBezszkodowyKlient) nowaSkladka *= 0.92;
        if (czyMaAlarm) nowaSkladka *= 0.95;
        // Widełki (90% - 125%)
        double minProg = obecnaSkladka * 0.90;
        double maxProg = obecnaSkladka * 1.25;
        if (nowaSkladka < minProg) nowaSkladka = minProg;
        if (nowaSkladka > maxProg) nowaSkladka = maxProg;
        return Math.round(nowaSkladka * 100.0) / 100.0;
    }
    public String pobierzPodsumowanieRyzyka() {
        if (poziomRyzyka >= 4) return "WYSOKIE";
        if (poziomRyzyka >= 2) return "ŚREDNIE";
        return "NISKIE";
    }

    public String getNumerPolisy() { return numerPolisy; }
    public String getKlient() { return klient; }
    @Override
    public String toString() {
        return String.format("Polisa nr: %s | Klient: %-15s | Składka: %.2f zł | Ryzyko: %s",
                numerPolisy, klient, obliczSkladkeKoncowa(), pobierzPodsumowanieRyzyka());
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Polisa polisa = (Polisa) o;
        return Objects.equals(numerPolisy, polisa.numerPolisy);
    }
}
