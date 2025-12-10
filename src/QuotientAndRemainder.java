import java.util.Scanner;
class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a dividend number: ");
        int n = input.nextInt();
        System.out.print("Enter a divisor number: ");
        int m = input.nextInt();
        int q = n/m;
        int r = n%m;
        System.out.println("The quotient is "+q);
        System.out.println("The remainder is "+r);
        input.close();
    }
}
