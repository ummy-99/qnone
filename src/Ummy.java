


public class Ummy {
    public static void main(String[] args) {
        AdvCalc sw = new AdvCalc();
        int r1= sw.add(5,3);
        int r2= sw.sub(7,2);
        int r3= sw.multi(2,5);
        int r4= sw.div(15,3);
        double r5 = sw.power(5,7);
        System.out.println(r1 + " " + r2 + " "  + r3 + " " + r4 + " " + r5);
    }
}