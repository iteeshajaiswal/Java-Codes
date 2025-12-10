import java.util.Scanner;
import java.lang.Math;
public class Quadratic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter values of a,b and c :");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double delta = (b * b) - (4 * a * c);
        System.out.println(delta);
        double x = Math.sqrt(delta);
        double root1 = (-b + x) / (2 * a);
        double root2 = (-b - x) / (2 * a);

        System.out.println("Root 1 = " + root1);
        System.out.println("Root 2 = " + root2);

        sc.close();
    }
}
