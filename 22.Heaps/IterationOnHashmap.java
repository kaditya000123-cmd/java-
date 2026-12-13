import java.util.*;

public class IterationOnHashmap {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("india ", 100);
        hm.put("china", 150);
        hm.put("us", 50);
        hm.put("indonesia", 6);
        hm.put("nepal", 5);
        // iteration 
        Set <String > keys =hm.keySet();
        System.out.println(keys);

        for(String K : keys) {
              System.out.println("key=" + K + ", value= "+ hm.get(K));
        }
    }
}
