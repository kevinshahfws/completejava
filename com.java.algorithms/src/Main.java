import java.sql.Array;

public class Main {
    public static void main(String[] args) {
        int[] example1 = new int[7];
        example1[0] = 20;
        example1[1] = 35;
        example1[2] = -15;
        example1[3] = 7;
        example1[4] = 55;
        example1[5] = 1;
        example1[6] = -22;

        for(int i = 0; i < example1.length; i++) {
           System.out.println(example1[i]);
        }
    }
}