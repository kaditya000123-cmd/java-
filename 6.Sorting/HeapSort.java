public class HeapSort {

    // Function to heapify a subtree rooted at index i
    public static void heapify(int arr[], int n, int i) {
        int largest = i;        // assume root is largest
        int left = 2 * i + 1;   // left child
        int right = 2 * i + 2;  // right child

        // check left child
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // check right child
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // if largest is not root
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // recursively heapify the affected subtree
            heapify(arr, n, largest);
        }
    }

    // Main heap sort function
    public static void heapSort(int arr[]) {
        int n = arr.length;

        // 1. Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // 2. Extract elements from heap
        for (int i = n - 1; i > 0; i--) {
            // move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // call heapify on reduced heap
            heapify(arr, i, 0);
        }
    }

    // Print array
    public static void printArr(int arr[]) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};

        heapSort(arr);

        printArr(arr);
    }
}