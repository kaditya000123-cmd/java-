/*
given the weight ans value of n items put there items in a knapsack of capacity w to get the maximum total 
value in the knapsack

value= [60,100,120]
weight= [10,20,30]
w = 50                 ans= 240
*/

import java.util.*;

public class Fractionalknapsack {
    public static void main(String[] args) {

        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int W = 50;

        double ratio[][] = new double[value.length][2];

        for (int i = 0; i < value.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = value[i] / (double) weight[i];
        }

        // Sort by value/weight ratio
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        double finalVal = 0;

        for (int i = ratio.length - 1; i >= 0; i--) {

            int idx = (int) ratio[i][0];

            if (capacity >= weight[idx]) {
                finalVal += value[idx];
                capacity -= weight[idx];
            } else {
                finalVal += ratio[i][1] * capacity;
                break;
            }
        }

        System.out.println("Final Value = " + finalVal);
    }
}