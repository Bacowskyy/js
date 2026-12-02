import java.util.List;
import java.util.concurrent.Callable;

public class Kasa implements Callable<Double> {
    private int numer;
    private List<Double> paragony;
    private LicznikKlientow licznik;

    public Kasa(int numer, List<Double> paragony, LicznikKlientow licznik) {
        this.numer = numer;
        this.paragony = paragony;
        this.licznik = licznik;
    }

    @Override
    public Double call() throws InterruptedException {
        double suma = 0;

        for (Double kwota : paragony) {
            Thread.sleep(100);
            suma += kwota;
            licznik.dodaj();
        }

        System.out.println("Kasa " + numer + " zamknięta (wątek "
                + Thread.currentThread().getName() + ")");

        return suma;
    }
}