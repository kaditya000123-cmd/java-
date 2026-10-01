// import java.util.Arrays;

// public class InbuiltSort {
//     public static void main(String[] args) {
//         int arr[] = {5, 4, 1, 3, 2};

//         Arrays.sort(arr);

//         // print array
//         System.out.println(Arrays.toString(arr));
//     }
// }/




// import java.util.Arrays;

// public class InbuiltSort {
//     public static void main(String[] args) {
//         int arr[] = {5, 4, 1, 3, 2};

//         Arrays.sort(arr,0,3);

//         // print array
//         System.out.println(Arrays.toString(arr));
//     }
// }




// import java.util.Arrays;
// import java.util.Collections;

// public class InbuiltSort {
//     public static void main(String[] args) {
//         Integer arr[] = {5, 4, 1, 3, 2};  // FIX: Integer, not int

//         Arrays.sort(arr, Collections.reverseOrder());

//         System.out.println(Arrays.toString(arr));
//     }
// }






import java.util.Arrays;
import java.util.Collections;

public class InbuiltSort {
    public static void main(String[] args) {
        Integer arr[] = {5, 4, 1, 3, 2};  // FIX: Integer, not int

        Arrays.sort(arr, 2,4,Collections.reverseOrder());

        System.out.println(Arrays.toString(arr));
    }
}