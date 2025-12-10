import java.util.Scanner;

public class FlipCoin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of times to flip the coin: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }
        int heads = 0;
        int tails = 0;
        for (int i = 0; i < n; i++) {
            double randomValue = Math.random();
            if (randomValue < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }
        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;
        System.out.println("Heads Count: " + heads);
        System.out.println("Tails Count: " + tails);
        System.out.printf("Heads Percentage: %.2f%%\n", headPercent);
        System.out.printf("Tails Percentage: %.2f%%\n", tailPercent);
        sc.close();
    }
}
