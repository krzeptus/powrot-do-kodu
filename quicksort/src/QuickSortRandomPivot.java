import java.util.ArrayList;
import java.util.Random;

public class QuickSortRandomPivot {
    private static final Random rand = new Random();

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static int randomPartition(int[] arr, int low, int high){
        int pivotIndex = low + rand.nextInt(high - low + 1);
        swap(arr, pivotIndex,high);
        return partiton(arr, low, high);
    }

    private static int partiton(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low - 1;

        for(int j = low; j < high; j++){
            if(arr[j] <= pivot){
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    public static void quickSort(int[] arr, int low, int high){
        if ( low < high){
            int pi = randomPartition(arr,low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static void printArray(int[] arr){
        for (int num : arr){
            System.out.print(num + " ");
        }
        System.out.println();
    }


}
