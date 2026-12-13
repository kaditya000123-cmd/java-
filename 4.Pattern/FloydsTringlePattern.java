

public class FloydsTringlePattern{
    static int  counter=1;
    public static void floydstrianglepattern(int n) {
        for(int i = 1; i<= n ; i++) {
            for(int j =1; j <= i; j++) {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        floydstrianglepattern(4);
    }
}