public class Main {
    public static void main(String[] args) {
        int[] values = {25, 62, 80, 49, 51, 12};
        int count = 0;

        for (int value : values) {
            if (value > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50 = " + count);
    }
}
