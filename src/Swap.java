import java.util.Scanner;
class Swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int n = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int m = input.nextInt();
        n = n+m;
        m = n-m;
        n = n-m;
        System.out.println("Now 1st number is :  " + n);
        System.out.println("Now 2nd number is :  " + m);
        input.close();
    }
}