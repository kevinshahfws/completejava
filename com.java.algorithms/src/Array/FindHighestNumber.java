package Array;

public class FindHighestNumber {

    public static void main(String[] args) {
        int[] inputArray = {78, 43, 10, 88, 50, 99, 0, -20};
        System.out.println(" ============= Highest Number ===============");
        System.out.println(getHighestNumber(inputArray));

        System.out.println(" ============= Lowest Number ===============");
        System.out.println(getLowestNumber(inputArray));
    }

    private static int getLowestNumber(int[] inputArray) {
        int lowestNumber = inputArray[0];
        for(int i=0; i<inputArray.length; i++) {
            if(inputArray[i] < lowestNumber){
                lowestNumber = inputArray[i];
            }
        }
        return lowestNumber;
    }

    private static int getHighestNumber(int[] inputArray) {
        int highestNumber = inputArray[0];
        for(int i=0; i<inputArray.length; i++) {
            if(inputArray[i] > highestNumber){
                highestNumber = inputArray[i];
            }
        }
        return highestNumber;
    }
}
