public class Main {
    public static void main(String[] args) {
        int[] marks = {72, 48, 90, 50, 35};
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = (double) total / marks.length;
        System.out.printf("Average mark = %.2f%n", average);

        for (int mark : marks) {
            String result = mark >= 50 ? "Pass" : "Fail";
            System.out.println(mark + ": " + result);
        }
    }
}
