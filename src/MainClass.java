// Main class - runs the program
public class MainClass {
    public static void main(String[] args) {

        // a) Area of Cylinder
        double radius = 5, height = 10;
        double cylArea = Cylinder.areaOfCylinder(radius, height);
        System.out.println("Area of Cylinder (r=5, h=10): " + cylArea);

        // b) Circumference of Circle
        double circRadius = 7;
        double circumference = Circle.circumferenceOfCircle(circRadius);
        System.out.println("Circumference of Circle (r=7): " + circumference);

        // c) Area of Triangle
        double base = 6, triHeight = 4;
        double triArea = Triangle.areaOfTriangle(base, triHeight);
        System.out.println("Area of Triangle (b=6, h=4): " + triArea);
    }
}


    
