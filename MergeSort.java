package assignment2;

public class MergeSort {

    private static int[] merge(int[] A1, int[] A2)              // this function will add the numbers to the new array sorting them from lowest to highest
    {
        // TASK 2.A.a
        int total = A1.length + A2.length;                      // create an int variable total which is the value of the length of A1 and A2
        int[] arr = new int[total];                             // Create a new int array the size of the int variable total
        int counter1 = 0;                                       // create 2 int variables called counter1 and 2, both with the value of 0
        int counter2 = 0;
        int i = 0;                                              // created int variable i, with the value of 0 which indicates the position of the array its on.

        while (counter1 < A1.length && counter2 < A2.length) {  // While loop which repeats until all the numbers of both arrays have been cycled through
            if (A1[counter1] <= A2[counter2]) {                 // If A1 at the index of counter1, is less then or equals to A2 at the index counter 2,
                arr[i++] = A1[counter1++];                      // It will take that value at A1[counter1] and insert into the array at the index of i
            } else {                                            // both i and counter1 will get increased by 1
                arr[i++] = A2[counter2++];                      // else, A2 is less than A1, so that value will be added to the array
            }                                                   // once again, increasing i and counter2 by 1.
        }

        while (counter1 < A1.length) {                          // while loop that will move the last value to the array if last value remains in A1
            arr[i++] = A1[counter1++];
        }

        while (counter2 < A2.length) {                          // while loop that will move the last value to the array if last value remains in A2
            arr[i++] = A2[counter2++];
        }

        return arr;
    }

    public static int[] mergesort(int[] A)                      // This function will split an array in half and sort them out in order, so the function sort can rearrange them in the right order
    {
        // TASK 2.A.b
        if (A.length <= 1) {                                    // If the length of A is 1, it is already sorted and no need to split again.
            return A;
        }

        int mid = A.length / 2;                                 // create a variable called mid, with the index of the middle of the array
        int[] A1 = new int[mid];                                // create new array with the length of mid
        int[] A2 = new int[A.length - mid];                     // create new array with the 2nd half of the array

        for (int i = 0; i < mid; i++) {                         // For loop which adds the numbers of the first half of the array to A1
            A1[i] = A[i];
        }

        for (int i = mid; i < A.length; i++) {                  // For loop which adds the numbers of the second half of the array to A2
            A2[i - mid] = A[i];
        }

        A1 = mergesort(A1);                                     // Recursive call which keeps halving the array until it contains 2 digits
        A2 = mergesort(A2);

        return merge(A1, A2);                                   // then merges/arranges them in into 1 array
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
        print(merge(new int[] {1,3,5,7,9}, new int[] {2,4,6,8}));
        print(mergesort(new int[] {5,2,8,1,3,9,7,4,6} ));
    }

}
