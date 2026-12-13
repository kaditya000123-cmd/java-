// public class Smallernumber{
//     public static int getsmallest(int numbers[]) {
//         int smallest=Integer.MAX_VALUE;
//         for(int i=0;i<numbers.length;i++) {
//             if(smallest>numbers[i]) {
//                 smallest=numbers[i];
//             }
//         }
//         return smallest;
//     }
//     public static void main(String[] args) {
//         int numbers[]={1,2,6,3,5};
//         System.out.println("largest value is:"+getsmallest(numbers));
//     }
// }
public class Smallernumber{
    public static int getsmallest(int numbers[]) {
        int smallest=Integer.MAX_VALUE;
        for(int i = 0 ; i < numbers.length;i++) {
            if(smallest > numbers[i]) {
                smallest=numbers[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int numbers[]={1,5,8,9,4};
        int indec=getsmallest(numbers);
        System.out.println("smsllestnumber:"+ indec);
    }
}