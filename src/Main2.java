import java.util.Scanner;

class Main2Class{
    public static void main(String[] args){
        Scanner bt= new Scanner(System.in);
        System.out.println("Enter radius of the cylinder:");
        double r1= bt.nextDouble();
        System.out.println("Enter height of cylinder:");
        double h1= bt.nextDouble();
        cylinder c=new cylinder(r1,h1);

        System.out.println("Enter base of triangle:");
        double b= bt.nextDouble();
        System.out.println("Enter height of triangle:");
        double h2= bt.nextDouble();
        triangle t= new triangle(b,h2);

        System.out.println("Enter radius of circle:");
        double r2= bt.nextDouble();
        circle cr= new circle(r2);

        System.out.println("Area of cylinder=" + c.areaCylinder());
        System.out.println("Area of triangle=" + t.areaTriangle());
        System.out.println("Circumference of circle=" + cr.circumference());
    }

}