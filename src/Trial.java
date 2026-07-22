import java.util.Scanner;
public class Trial {
    public static char grade(double m){
        char g;
        if(m<=100  &&  m>=90){
            return g='A';
        }
        else if(m<=89  &&  m>=60){
            return g='B';
        }
        else{
            return g='F';
        }
            }
        public static void display(double m) {
            System.out.println("student grade is: ");
        }
        public static void main(String[] args){
        Scanner bt= new Scanner(System.in);
            System.out.println("enter a number:");
        double m= bt.nextDouble();
        char gr= grade(m);
            System.out.println(gr);
        }

}
    
