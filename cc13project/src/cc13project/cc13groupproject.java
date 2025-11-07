package cc13project;

// CRIZ ROMANES // EUAN JORN MERCADO // ISAIAH SUSANA

import java.io.*;
import java.util.*;

public class cc13groupproject {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        try {
            File inputFile = new File("input.txt");
            Scanner scanner = new Scanner(inputFile);

            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Error: Could not read input.txt");
            return;
        }


        int[] arr = new int[numbers.size()];
        for (int i = 0; i < numbers.size(); i++) {
            arr[i] = numbers.get(i);
        }


        System.out.println("Unsorted array:");
        printArray(arr);

    
        heapSort(arr);


        System.out.println("Array sorted using Heap Sort:");
        printArray(arr);


        try {
            FileWriter writer = new FileWriter("output.txt");
            for (int num : arr) {
                writer.write(num + " ");
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing to output.txt");
        }
    }


    public static void heapSort(int[] arr) {
        int n = arr.length;

     
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }


        for (int i = n - 1; i > 0; i--) {
        
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

        
            heapify(arr, i, 0);
        }
    }

  
    public static void heapify(int[] arr, int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && arr[left] > arr[largest])
            largest = left;

        if (right < size && arr[right] > arr[largest])
            largest = right;

        if (largest != root) {
            int temp = arr[root];
            arr[root] = arr[largest];
            arr[largest] = temp;

            heapify(arr, size, largest);
        }
    }

   
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n");
    }
}
