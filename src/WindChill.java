import java.util.Scanner;

public class WindChill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit   : ");
        double t = input.nextInt();
        System.out.print("Enter speed in miles per hour     : ");
        double v = input.nextInt();
        if(t>50 && v>3 && v<120) {
            double w = 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);
            System.out.println("Temperature of the Wind chill is "+w);
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
