import java.util.Scanner;
class cylinder{
    double radius, height;
    cylinder(double r,double h){
        radius=r;
        height=h;}
    double areaCylinder() {
        return 2 * 3.14 * radius * (radius + height);
    }

    }
    class  triangle {
        double height, base;

        triangle(double b, double h) {
            base = b;
            height = h;
        }

        double areaTriangle() {
            return 0.5 * base * height;
        }
    }
    class circle {
        double radius;

        circle(double r) {
            radius = r;
        }

        double circumference() {
            return 2 * 3.14 * radius;
        }
    }




