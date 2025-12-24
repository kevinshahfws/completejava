package Patterns;

public class SimplePattern {
    public static void main(String[] args) {
        generatePattern(5, 6);
    }

    private static void generatePattern(int row, int col) {
        for(int i=0; i<row; i++) {
            for(int j=0; j< col; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
