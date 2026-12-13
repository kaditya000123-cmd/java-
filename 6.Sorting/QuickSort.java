// public class QuickSort {
//     public static void printArr(int arr[]) {
//      for(int i=0;i<arr.length;i++) {
//         System.out.print(arr[i]+" ");
//      }
//      System.out.println();
//     }
//     public static void QuickSort(int arr[], int start, int end) {
//     if (start >= end) {
//         return;
//     }

//     int Pidk = partition(arr, start, end);

//     // left part
//     QuickSort(arr, start, Pidk - 1);

//     // right part
//     QuickSort(arr, Pidk + 1, end);
// }
//     public static int partition(int arr[],int start,int end) {
//         int pivot =arr[end];
//         int i=start-1;
//         for(int j=start;j<end;j++) {
//             if(arr[j]<=pivot) {
//                 i++;

//                 // swap
//                 int temp=arr[j];
//                 arr[j]=arr[i];
//                 arr[i]=temp;
//             }
//         }
//         i++;
//         int temp=pivot;
//         arr[end]=arr[i];
//         arr[i]=temp;
//         return i;
//     }
//     public static void main(String[] args) {
//         int arr[]={6,3,9,8,2,5,6};
//         QuickSort(arr,0,arr.length-1);
//         printArr(arr);
//     }

// }