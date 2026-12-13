public class workBreakProblem {

    public static boolean wordBreak(String key) {
        if (key.length() == 0) {
            return true;
        }

        for (int i = 1; i <= key.length(); i++) {
            if (search(key.substring(0, i))
                    && wordBreak(key.substring(i))) {
                return true;
            }
        }

        return false;
    }

    public static boolean search(String word) {
        // Implement dictionary/trie search here
        return true;
    }

    public static void insert(String word) {
        // Implement trie insertion here
    }

    public static void main(String[] args) {

        String[] arr = {"i", "like", "samsung"};

        for (int i = 0; i < arr.length; i++) {
            insert(arr[i]);
        }

        String key = "ilikesamsung";

        System.out.println(wordBreak(key));
    }
}