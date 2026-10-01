// public class SeachInRotatedArray {

//     public static int search(int[] nums, int target) {

//         int left = 0;
//         int right = nums.length - 1;

//         while (left <= right) {

//             int mid = left + (right - left) / 2;

//             // Target mil gaya
//             if (nums[mid] == target) {
//                 return mid;
//             }

//             // Left half sorted hai
//             if (nums[left] <= nums[mid]) {

//                 // Target left half me hai
//                 if (nums[left] <= target && target < nums[mid]) {
//                     right = mid - 1;
//                 } 
//                 // Target right half me hai
//                 else {
//                     left = mid + 1;
//                 }

//             } 
//             // Right half sorted hai
//             else {

//                 // Target right half me hai
//                 if (nums[mid] < target && target <= nums[right]) {
//                     left = mid + 1;
//                 } 
//                 // Target left half me hai
//                 else {
//                     right = mid - 1;
//                 }
//             }
//         }

//         // Target nahi mila
//         return -1;
//     }


//     public static void main(String[] args) {

//         int nums[] = {4, 5, 6, 7, 0, 1, 2};

//         int target = 6;

//         int result = search(nums, target);

//         System.out.println("Index: " + result);
//     }
// }
