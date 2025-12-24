package Patterns;

public class IncrementPattern {
    public static void main(String[] args) {
        generateStarPattern(5, 6);
        generateNumberPattern(5);
        generateConNumberPattern(5);
        generateReverseStarPattern(5);
        generateReverseNumberPattern(7);
    }

    private static void generateStarPattern(int row, int col) {
        for(int i=0; i<row; i++) {
            for(int j=0; j<=col; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static void generateNumberPattern(int row) {
        for(int i=1; i<=row; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    private static void generateConNumberPattern(int row) {
        for(int i=1; i<=row; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    private static void generateReverseStarPattern(int row) {
        for(int i=0; i<=row; i++) {
            for(int j=row-i; j>=0; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static void generateReverseNumberPattern(int row) {
        for(int i=1; i<=row; i++) {
            for(int j=1; j<=row-i+1; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
