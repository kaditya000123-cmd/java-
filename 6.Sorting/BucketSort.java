
//  import java.util.*;

// public class BucketSort {
//     public static void bucketSort(float arr[]) {
//         int n = arr.length;
//         if (n <= 0) return;

//         // 1. Create buckets
//         ArrayList<Float>[] buckets = new ArrayList[n];
//         for (int i = 0; i < n; i++) {
//             buckets[i] = new ArrayList<>();
//         }

//         // 2. Add elements into buckets
//         for (int i = 0; i < n; i++) {
//             int bucketIndex = (int)(arr[i] * n); // index calculation
//             buckets[bucketIndex].add(arr[i]);
//         }

//         // 3. Sort individual buckets
//         for (int i = 0; i < n; i++) {
//             Collections.sort(buckets[i]);
//         }

//         // 4. Concatenate all buckets into original array
//         int index = 0;
//         for (int i = 0; i < n; i++) {
//             for (float value : buckets[i]) {
//                 arr[index++] = value;
//             }
//         }
//     }

//     public static void main(String[] args) {
//         float arr[] = {0.42f, 0.32f, 0.23f, 0.52f, 0.25f, 0.47f};

//         bucketSort(arr);

//         System.out.println(Arrays.toString(arr));
//     }
// }