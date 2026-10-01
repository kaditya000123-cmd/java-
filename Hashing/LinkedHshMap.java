// keys are inserted ordered
// LinkedHashmap <k,v> hm = new LinkedHashMap<>();
// all back operation are same in this code

import java.util.LinkedHashMap;

public class LinkedHshMap {
    public static void main(String[] args) {
       LinkedHashMap <String , Integer> lhm = new LinkedHashMap<>();
       lhm.put("india", 100);
       lhm.put("china", 150);
       lhm.put("us", 50);

       System.out.println(lhm);
}
}
