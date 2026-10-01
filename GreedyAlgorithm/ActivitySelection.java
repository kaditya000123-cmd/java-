/*
you are given n activity with their start and end times select the minimum number or activity that can be performed 
by a single person , assuming that a person can only work on a single . activity at a time . activity are sorted according to 
the end time 

start = [10,12,20]
end = [20,25,30]     ans =2
*/


// import java.util.*;
// public class ActivitySelection{
//     public static void main(String[] args) {
//         int start[]={1,3,0,5,8,5};
//         int end[]= {2,4,6,7,9,9};

//         // end time basic sorted 
//         int MaxAct=0;
//         ArrayList<Integer> ans = new ArrayList<>();
//         // 1st activity 
//         MaxAct=1;
//         ans.add(0);
//         int lastEnd = end[0];
//         for (int i=1;i<end.length;i++) {
//             if(start[i] >= lastEnd) {
//                 //activity selection
//                 MaxAct++;
//                 ans.add(i);
//                 lastEnd=end[i];
//             }
//         }
//         System.out.println("max Activity="+MaxAct);
//         for(int i=0;i<ans.size();i++) {
//             System.out.print("A"+ans.get(i)+ " ");
//         }
//         System.out.println();
//     }
// }




import java.util.*;

public class ActivitySelection {
    public static void main(String[] args) {

        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        // Store activity number, start time, end time
        int activities[][] = new int[start.length][3];

        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;       // activity id
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        // Sort according to end time
        Arrays.sort(activities, Comparator.comparingInt(o -> o[2]));

        int maxAct = 1;
        ArrayList<Integer> ans = new ArrayList<>();

        // Select first activity
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];

        // Select remaining activities
        for (int i = 1; i < activities.length; i++) {
            if (activities[i][1] >= lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("Max Activities = " + maxAct);

        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
        System.out.println();
    }
}