package assignment2;

public class HeapOfBinaryTries {
    private BinaryTrie[] A;
    private int heapsize;

    private void heapify(int i)
    {
        // TASK 3.A.a
        int left = i * 2 + 1;                                       // index of left child
        int right = i * 2 + 2;                                      // index of right child
        int smallest = i;                                           // Assume current node is the smallest one

        if (left < heapsize && A[left].compare(A[smallest])) {      // if statement which checks if the left child exists and is smalled then the current node
            smallest = left;                                        // smallest is assigned as left child
        }

        if (right < heapsize && A[right].compare(A[smallest])) {    // if statement which checks if the left child exists and is smalled then the current node
            smallest = right;                                       // smallest is assigned as right child
        }

        if (smallest != i) {                                        // If the smallest node is not the current node
            BinaryTrie temp = A[i];                                 // Swap the smallest
            A[i] = A[smallest];
            A[smallest] = temp;

            heapify(smallest);                                      // and recurse
        }

    }

    public HeapOfBinaryTries(BinaryTrie[] A)
    {
        // TASK 3.A.b
        this.A = A;                                         // Store the input array
        this.heapsize = A.length;                           // Set the heapsize to the length of A

        for (int i = (heapsize / 2) - 1; i >= 0; i--) {     // for loop which builds heap / rearranges the array
            heapify(i);
        }
    }

    public BinaryTrie extractMin()
    {
        // TASK 3.A.c
        if (heapsize <= 0) {                                // If the heapsize = 0
            throw new RuntimeException("Heap underflow");   // Heap underflow occurs and to avoid an error
        }                                                   // add throw new RuntimeException

        BinaryTrie min = A[0];                              // Create variable min as the start of the array
        A[0] = A[heapsize - 1];                             // Replace the start with the last element of the heap
        heapsize--;                                         // Decrease the size of the heap by 1

        heapify(0);                                       // Restore the heap property

        return min;                                         // Return the minimum element
        
    }

    public void insert(BinaryTrie x) {
        // TASK 3.A.d
        if (heapsize == A.length) {                         // If the heapsize is the same length as the array
            throw new RuntimeException("Heap overflow");    // Nothing can be added as it will cause an overflow
        }                                                   // add throw new RuntimeException to prevent error

        A[heapsize] = x;                                    // Place x at the next available position in the array
        int i = heapsize;                                   // new variable i with the value of the heapsize
        heapsize++;                                         // increase the heapsize by 1

        while (i > 0) {                                     // While loop which will bubble up / fix the min-heap property
            int parent = (i - 1) / 2;                       // create int variable parent

            if (A[i].compare(A[parent])) {                  // compare the current node to the parent, if smaller
                BinaryTrie temp = A[i];                     // Swap the current node with the parent
                A[i] = A[parent];
                A[parent] = temp;

                i = parent;                                 // Move up to the parents index
            } else {                                        // Else stop
                break;                                      // as min-heap property is satisfied
            }
        }
    }

    public int size()
    {
        return heapsize;
    }
}
