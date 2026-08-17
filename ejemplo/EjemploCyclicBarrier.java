import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EjemploCyclicBarrier {

    // El barrier se activa cuando 3 hilos lleguen al punto de espera
    private static final int NUM_HILOS = 3;
    private static final CyclicBarrier barrier = new CyclicBarrier(NUM_HILOS, () -> {
        System.out.println(">>> ¡Todos los hilos terminaron la fase 1! Continuando juntos...");
    });

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(NUM_HILOS);

        for (int i = 1; i <= NUM_HILOS; i++) {
            final int idHilo = i;
            executor.submit(() -> {
                try {
                    System.out.println("Hilo " + idHilo + ": Procesando datos individuales...");
                    Thread.sleep((long) (Math.random() * 1000)); // Simula trabajo variable

                    // Punto de sincronización: todos esperan aquí
                    System.out.println("Hilo " + idHilo + ": Esperando en la barrera...");
                    barrier.await(); 

                    System.out.println("Hilo " + idHilo + ": Ejecutando tarea conjunta final.");
                } catch (InterruptedException | BrokenBarrierException e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
    }
}   