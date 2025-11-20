import java.util.concurrent.Callable;
import models.Results;

public class BenchMarking {

    public static void main(String[] args) throws Exception {

        Callable<Void> funCallable = () -> {
            funcion1();
            return null;
        };

        Results r = medir_tiempo(funCallable);
        System.out.println(r);
    }

    public static Results medir_tiempo(Callable<Void> func) {
        try {
            long inicio = System.nanoTime();
            func.call();
            long fin = System.nanoTime();

            return new Results(
                    1,
                    "funcion1()",
                    (fin - inicio) / 1_000_000_000.0
            );

        } catch (Exception e) {
            throw new RuntimeException("Error al medir el tiempo de ejecución ", e);
        }
    }

    public static void funcion1() {
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }
    }
}
