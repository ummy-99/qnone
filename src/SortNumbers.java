// SortNumbers.java
public class SortNumbers {
    public static void main(String[] args) {
        int start = 12, end = 200;

        OddNumbers odd = new OddNumbers();
        EvenNumbers even = new EvenNumbers();
        PrimeNumbers prime = new PrimeNumbers();

        odd.displayOdd(start, end);
        System.out.println();
        even.displayEven(start, end);
        System.out.println();
        prime.displayPrime(start, end);
    }
}