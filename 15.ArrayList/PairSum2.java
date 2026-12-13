
import java.util.ArrayList;

public class PairSum2 {

    public static boolean pairsum(ArrayList<Integer> list, int target) {

        int n = list.size();

        if (n < 2) {
            return false;
        }

        // Step 1: Find breaking point
        int bp = n - 1;

        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        // Step 2: Set pointers
        int lp = (bp + 1) % n;
        int rp = bp;

        // Step 3: Check pair sum
        while (lp != rp) {

            int sum = list.get(lp) + list.get(rp);

            if (sum == target) {
                return true;
            }

            if (sum < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int target = 5;

        System.out.println(pairsum(list, target));
    }
}
