import java.util.Scanner;
public class OddOrEven {
    public static void main(String []args){

        Scanner ly = new Scanner(System.in);

        System.out.println("enter a number: ");
        int number = ly.nextInt();
        if(number%2 == 0) {
            System.out.println(" the number is even:");
        }
        else {
        System.out.println(" the number is odd:");
        }
    }

}