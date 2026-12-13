

//     public static int search(int arr[], int target, int start, int end) {
//         if (start > end) {
//             return -1;
//         }

//         int mid = start + (end - start) / 2;

        
//         if (arr[mid] == target) {
//             return mid;
//         }

//         // Left half sorted
//         if (arr[start] <= arr[mid]) {
//             // Case A: target in left
//             if (arr[start] <= target && target < arr[mid]) {
//                 return search(arr, target, start, mid - 1);
//             } else {
//                 // Case B: go right
//                 return search(arr, target, mid + 1, end);
//             }
//         }
//         // Right half sorted
//         else {
//             // Case C: target in right
//             if (arr[mid] < target && target <= arr[end]) {
//                 return search(arr, target, mid + 1, end);
//             } else {
//                 // Case D: go left
//                 return search(arr, target, start, mid - 1);
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int arr[] = {4, 5, 6, 7, 0, 1, 2};
//         int TarIdx = search(arr, 7, 0, arr.length - 1);

//         System.out.println("Target index: " + TarIdx);
//     }
// }


 

 