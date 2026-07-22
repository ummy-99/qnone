public class AverageMarks {

    static int[] marks = {95, 76, 50, 59, 63, 44, 70, 80, 68, 99};

    // Return method - calculates and returns the average
    static double getAverage(int[] marks) {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return (double) sum / marks.length;
    }

    // Void method - displays the average result
    static void displayAverage(int[] marks) {
        double avg = getAverage(marks);
        System.out.println("Marks: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
        System.out.println("Average Marks: " + avg);
    }

    public static void main(String[] args) {
        displayAverage(marks);
    }
}
