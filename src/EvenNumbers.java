// EvenNumbers.java
public class EvenNumbers {
    public void displayEven(int start, int end) {
        System.out.println("EVEN NUMBERS between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) System.out.print(i + " ");
        }
        System.out.println();
    }
}