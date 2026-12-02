public class LicznikKlientow {
    private int liczba = 0;

    public synchronized void dodaj() {
        liczba++;
    }

    public synchronized int getLiczba() {
        return liczba;
    }
}