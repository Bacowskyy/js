import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.*;

public class Sklep {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        LicznikKlientow licznik = new LicznikKlientow();

        List<Kasa> kasy = new ArrayList<>();

        kasy.add(new Kasa(1, List.of(12.50, 48.00, 7.99), licznik));
        kasy.add(new Kasa(2, List.of(105.20, 15.30), licznik));
        kasy.add(new Kasa(3, List.of(3.50, 22.10, 64.40, 9.99), licznik));
        kasy.add(new Kasa(4, List.of(250.00, 31.75, 18.25), licznik));

        double lacznyUtarg = 0;

        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {

            List<Future<Double>> wyniki = executor.invokeAll(kasy);

            for (int i = 0; i < wyniki.size(); i++) {
                double utarg = wyniki.get(i).get();

                System.out.printf("Utarg kasy %d: %.2f zł%n", i + 1, utarg);

                lacznyUtarg += utarg;
            }

            System.out.printf("Łączny utarg: %.2f zł%n", lacznyUtarg);
        }

        System.out.println("Obsłużeni klienci: " + licznik.getLiczba());
    }
}