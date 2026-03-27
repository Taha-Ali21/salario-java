package app2.lloguers;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        // 1. Create objects
        Immoble i1 = new Immoble(1, "Carrer Major 10", "Pis", 1000, 15, 10);
        Immoble i2 = new Immoble(2, "Av. Catalunya 5", "Local", 2000, 18, 12);

        // 2. Create thread pool
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // =========================
        // WITH RETURN (Callable)
        // =========================
        Future<Double> f1 = executor.submit(new CalculLloguerEnParalelAmbRetorn(i1));
        Future<Double> f2 = executor.submit(new CalculLloguerEnParalelAmbRetorn(i2));

        System.out.println("Ingres net i1: " + f1.get());
        System.out.println("Ingres net i2: " + f2.get());

        // =========================
        // WITHOUT RETURN (Runnable)
        // =========================
        executor.execute(new CalculLloguerEnParalelSenseRetorn(i1));
        executor.execute(new CalculLloguerEnParalelSenseRetorn(i2));

        // 3. Close executor
        executor.shutdown();
    }
}