// OddNumbers.java
public class OddNumbers {
    public void displayOdd(int start, int end) {
        System.out.println("ODD NUMBERS between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) System.out.print(i + " ");
        }
        System.out.println();
    }
}