import controllers.SortMethods;
import models.Results;

public class App {

    public static void main(String[] args) {

        SortMethods sorter = new SortMethods();

        int sampleSize = 50000;
        int[] dataOriginal = generateRandomArray(sampleSize);

        // Burbuja mejorado
        int[] data1 = dataOriginal.clone();
        double time1 = measureTime(() -> sorter.bubbleImproved(data1));
        Results r1 = new Results(sampleSize, "Burbuja Mejorado", time1);
        System.out.println(r1);

        // Shell sort
        int[] data2 = dataOriginal.clone();
        double time2 = measureTime(() -> sorter.shellSort(data2));
        Results r2 = new Results(sampleSize, "Shell Sort", time2);
        System.out.println(r2);

        // Merge sort
        int[] data3 = dataOriginal.clone();
        double time3 = measureTime(() -> sorter.mergeSort(data3));
        Results r3 = new Results(sampleSize, "Merge Sort", time3);
        System.out.println(r3);
    }

    // Generar arreglo aleatorio
    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 100000);
        }
        return arr;
    }

    // Medición simple de tiempo
    private static double measureTime(Runnable method) {
        long start = System.nanoTime();
        method.run();
        long end = System.nanoTime();
        return (end - start) / 1_000_000_000.0; 
    }
}
