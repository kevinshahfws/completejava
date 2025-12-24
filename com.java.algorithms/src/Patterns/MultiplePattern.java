package Patterns;

public class MultiplePattern {
    public static void main(String[] args) {
        generateStarPattern(5);
        generateReverseStarPattern(5);
    }

    private static void generateStarPattern(int row) {
        for(int i=0; i<row; i++) {
            for(int j=0; j<row-i-1; j++) {
                System.out.print(" ");
            }
            for(int j=0; j<i*2+1; j++) {
                System.out.print("*");
            }
            for(int j=0; j<row-i-1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    private static void generateReverseStarPattern(int row) {
        for(int i=0; i<row; i++) {
            for(int j=0; j<i; j++) {
                System.out.print(" ");
            }
            for(int j=0; j<row*2-(2*i + 1); j++) {
                System.out.print("*");
            }
            for(int j=0; j<i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
