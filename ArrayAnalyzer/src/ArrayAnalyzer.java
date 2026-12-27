public class ArrayAnalyzer {
    public static void main(String[] args) {

        int[] numbers = {12, 25, 7, 40, 18, 5};

        int max = numbers[0];
        int min = numbers[0];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < min) {
                min = numbers[i];
            }

            sum += numbers[i];
        }

        double average = (double) sum / numbers.length;

        System.out.println("Largest number: " + max);
        System.out.println("Smallest number: " + min);
        System.out.println("Average: " + average);
    }
}
