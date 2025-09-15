package assignment2;

public class QuickSort {

    private static int partition(int[] A, int p, int r) {       // This function adds a pivot to the array and rearranges the array around that pivot
        // TASK 2.B.a
        int pivot = A[r];                                       // Create int variable pivot at the end of the array, a pivots location can vary
        int i = p - 1;                                          // Create int variable i to 1 number underneath the pivot

        for (int j = p; j < r; j++) {                           // for loop which repeats until the j (value of the pivot) is greater than the last number
            if (A[j] <= pivot) {                                // if the array at the index of j is less then the pivot
                i++;                                            // i gets increased by 1

                int temp = A[i];                                // and the value of i and j get swapped
                A[i] = A[j];
                A[j] = temp;
            }
        }

        int temp = A[i + 1];                                    // Swap the pivot so it is in the correct position
        A[i + 1] = A[r];
        A[r] = temp;

        return i + 1;                                           // return the pivot index
    }

    private static void quicksort(int[] A, int p, int r)
    {
        // TASK 2.B.b
        if (p < r) {
            int q = partition(A, p, r);                         // partitions the array and the pivot index
            quicksort(A, p, q - 1);                          // Recursive call which sorts left side of array
            quicksort(A, q + 1, r);                         // Recursive call which sorts left side of array
        }
    }

    public static void quicksort(int[] A)
    {
        quicksort(A, 0, A.length-1);
    }

    private static void print(int[] A)
    {
        for (int i=0; i<A.length; i++)
        {
            System.out.print(A[i] + ((i<A.length-1)?", ":""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] A = new int[] {5,2,8,1,3,9,7,4,6};
        quicksort(A);
        print(A);
    }

}
