package app2.lloguers;

import java.util.concurrent.Callable;

public class CalculLloguerEnParalelAmbRetorn implements Callable<Double> {

    private Immoble immoble;

    public CalculLloguerEnParalelAmbRetorn(Immoble immoble) {
        this.immoble = immoble;
    }

    @Override
    public Double call() {
        immoble.calcularIngresNet();
        return immoble.getIngresNet();
    }
}