// PrimeNumbers.java
public class PrimeNumbers {
    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public void displayPrime(int start, int end) {
        System.out.println("PRIME NUMBERS between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
        System.out.println();
    }
}