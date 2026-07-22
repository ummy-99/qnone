import java.util.Scanner;

public class Learn {
    static void add(int a, int b){
        int c = a + b;
        System.out.println("answer is: " + c);
    }

    static int subtractNum(int d, int e){
        int z = d - e;
        return z;
    }

    public static void main(String[] args){
//        add(4, 6);

        Scanner n1 = new Scanner(System.in);
        Scanner n2 = new Scanner(System.in);

        System.out.println("enter numbers: ");
        int num1 = n1.nextInt();
        int num2 = n2.nextInt();

        System.out.println("first number = " + num1 + " second number = " + num2 );

        int answer = subtractNum(num2, num1);
        System.out.println("Answer is: " + answer);

    }
}
