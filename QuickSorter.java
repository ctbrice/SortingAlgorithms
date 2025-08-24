/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.time.Duration;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author coope
 */
public final class QuickSorter {

    public enum PivotStrategy {
        FIRST_ELEMENT,
        RANDOM_ELEMENT,
        MEDIAN_OF_THREE_RANDOM_ELEMENTS,
        MEDIAN_OF_THREE_ELEMENTS
    }
    
    public static <E extends Comparable<E>> Duration timedQuickSort(ArrayList<E> list, PivotStrategy pivotStrategy)
    {
        if(list == null || pivotStrategy == null)
        {
            throw new NullPointerException("One of the inputs is null.");
        }
        
        long startTime = System.nanoTime();

        quickSort(list, 0, list.size() - 1, pivotStrategy);

        return Duration.ofNanos(System.nanoTime() - startTime);
    }

    // Core quicksort logic using the selected pivot strategy
    private static <E extends Comparable<E>> void quickSort(ArrayList<E> list, int low, int high, PivotStrategy strategy) {
        if (low < high) {
            int pivotIndex = partition(list, low, high, strategy);
            quickSort(list, low, pivotIndex - 1, strategy);
            quickSort(list, pivotIndex + 1, high, strategy);
        }
    }

    // Partition logic using different pivot strategies
    private static <E extends Comparable<E>> int partition(ArrayList<E> list, int low, int high, PivotStrategy strategy) {
        int pivotIndex = choosePivot(list, low, high, strategy);
        E pivotValue = list.get(pivotIndex);
        swap(list, pivotIndex, high); // move pivot to end
        int storeIndex = low;

        for (int i = low; i < high; i++) {
            if (list.get(i).compareTo(pivotValue) < 0) {
                swap(list, i, storeIndex);
                storeIndex++;
            }
        }

        swap(list, storeIndex, high); // move pivot to final place
        return storeIndex;
    }

    private static <E extends Comparable<E>> int choosePivot(ArrayList<E> list, int low, int high, PivotStrategy strategy) {
        Random rand = new Random();
        switch (strategy) {
            case FIRST_ELEMENT: return low;
            case RANDOM_ELEMENT: return low + rand.nextInt(high - low + 1);
            case MEDIAN_OF_THREE_ELEMENTS:
                int mid = low + (high - low) / 2;
                E a = list.get(low), b = list.get(mid), c = list.get(high);
                if ((a.compareTo(b) > 0) != (a.compareTo(c) > 0)) return low;
                else if ((b.compareTo(a) > 0) != (b.compareTo(c) > 0)) return mid;
                else return high;
            case MEDIAN_OF_THREE_RANDOM_ELEMENTS:
                int i = low + rand.nextInt(high - low + 1), j  = low + rand.nextInt(high - low + 1), k = low + rand.nextInt(high - low + 1);
                E x = list.get(i), y = list.get(j), z = list.get(k);
                if ((x.compareTo(y) > 0) != (x.compareTo(z) > 0)) return i;
                else if ((y.compareTo(x) > 0) != (y.compareTo(z) > 0)) return j;
                else return k;
            default:
                return 0;
        }
    }

    private static <E> void swap(ArrayList<E> list, int i, int j) {
        E tmp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, tmp);
    }
    
    public static ArrayList<Integer> generateRandomList(int size)
    {
        if(size < 0)
            throw new IllegalArgumentException();
        
        ArrayList list = new ArrayList<Integer>();
        Random rand = new Random();
        
        for(int i = 0; i < size; i++)
        {
            list.add(rand.nextInt());
        }
        return list;
        
    }
}