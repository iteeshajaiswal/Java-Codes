import java.util.Scanner;
import java.lang.Math;
public class distance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter X coordinate");
        double x = sc.nextDouble();
        System.out.println("Enter Y coordinate");
        double y = sc.nextDouble();
        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        System.out.println(distance);
        sc.close();

    }
}
