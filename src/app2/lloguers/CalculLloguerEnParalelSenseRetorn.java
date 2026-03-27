package app2.lloguers;

public class CalculLloguerEnParalelSenseRetorn implements Runnable {

    private Immoble immoble;

    public CalculLloguerEnParalelSenseRetorn(Immoble immoble) {
        this.immoble = immoble;
    }

    @Override
    public void run() {
        immoble.calcularIngresNet();
        System.out.println(immoble);
    }
}