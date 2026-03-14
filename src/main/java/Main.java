import java.util.Random;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int smallSize = 30;
        int largeSize = 100000;

        int[] smallArray = generateRandomArray(smallSize);
        int[] largeArray = generateRandomArray(largeSize);

        SortStrategy[] strategies = {
                new BubbleSort(),
                new MergeSort(),
                new QuickSort()
        };

        String[] names = {
                "Bubble Sort",
                "Merge Sort",
                "Quick Sort"
        };

        SortContext context = new SortContext();

        System.out.println("----- SMALL ARRAY TEST -----");

        for (int i = 0; i < strategies.length; i++) {

            int[] copy = Arrays.copyOf(smallArray, smallArray.length);

            context.setStrategy(strategies[i]);

            long start = System.nanoTime();
            context.executeSort(copy);
            long end = System.nanoTime();

            System.out.println(names[i] + " time: " + (end - start) + " ns");
        }

        System.out.println("\n----- LARGE ARRAY TEST -----");

        for (int i = 0; i < strategies.length; i++) {

            int[] copy = Arrays.copyOf(largeArray, largeArray.length);

            context.setStrategy(strategies[i]);

            long start = System.nanoTime();
            context.executeSort(copy);
            long end = System.nanoTime();

            System.out.println(names[i] + " time: " + (end - start) + " ns");
        }
    }

    public static int[] generateRandomArray(int size) {

        Random random = new Random();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10000);
        }

        return array;
    }
}