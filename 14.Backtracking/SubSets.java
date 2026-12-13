public class SubSets{
    public static void FindSubSets(String str, String ans, int i) {
        // base case 
        if(i==str.length()) {
            if(ans.length()==0) {
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return;
        }
        // yes choice
        FindSubSets(str, ans+str.charAt(i), i+1);
        // no choice 
        FindSubSets(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str="abc";
        FindSubSets(str," ",0);
    }
}