package assignment2;

public class DivideAndConquer {

    public static int fibonacci(int n) {                    // fibonacci takes a n2 and adds it with n1 etc.
        // TASK 1.A.a

        if(n == 0) {                                        // If function to say if the number n from the parameter
            return 0;                                       // is 0, it will return 0
        }
        else if (n == 1) {                                  // Else if function to say if the number n from the
            return 1;                                       // parameter is 1, it will return 1
        }
        else {                                              // Else function if n is not 1 or 2, it will keep calling
            return fibonacci(n-1) + fibonacci(n-2);   // itself until the value of N will hit 0 adding all the results.
        }
    }

    public static int search(int[] A, int v)        // Binary search which will find which position the int v is by constantly splitting the array in half and finding which half it is in.
    {
        // TASK 1.A.b
                                                    // Assign the fields of low, high and mid
        int low = 0;                                // low = 0
        int high = A.length - 1;                    // high = the length of the array - 1 because first digit of the array = 0 not 1.
        int mid;

        while (low <= high) {                       //makes a while loop which while low is less than or equals to high
            mid = low + (high - low) / 2;           //assigns the value of mid to be the average of high and low

            if (A[mid] == v) {                      // if the index of A == the value of v
                return mid;                         // it will return the value of mid which is the index of A
            }

            else if (A[mid] < v) {                  // if the index of A is less than V, that means the data is in the
                low = mid + 1;                      // second half (5->9) of the array, making low the new mid, and mid gets
            }                                       // re-assigned to be the average of new low and the high

            else {                                  // if the index of A is greater than V, that means the data is in the
                high = mid - 1;                     // first half (0 -> 4) of the array, making high the new mid and mid
            }                                       // gets re-assigned to be the average of the low and the new high
        }
        return -1;
    }

    public static void hanoi(int n, char A, char B, char C)                             // hanoi is 3 rod with discs of different sizes, cannot stack bigger discs on smaller ones, must rearrange all discs biggest to smallest to rod C
    {
        if (n == 0) {                                                                   // If n == 0, there are no discs to move so return undefined.
            return;
        }
        // TASK 1.A.c
        hanoi(n - 1, A, C, B);                                                       // Recursive call to itself that moves the smaller stack of n-1 discs to the middle rod B, each time subtracting n by 1 so it doesn't recall infinitely
        System.out.println("Moved disc " + n + " from rod " + A + " to rod " + C);      // prints out which disc has moved

        hanoi(n -1, B, A, C);                                                        //Recursive call to itself that moves the smaller stack on n-1 disc from B to C.


    }

    public static void main(String[] args) {
        for (int i=0; i<10; i++) {
            System.out.println(fibonacci(i));
        }
        System.out.println();
        for (int i=0; i<10; i++) {
            System.out.println(search(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, i));
        }
        System.out.println();
        hanoi(4, 'A', 'B', 'C');
    }
}
