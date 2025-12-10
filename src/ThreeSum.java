import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array : ");
        int N = sc.nextInt();
        int[] a = new int[N];
        System.out.println("Enter array elements:");
        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
        }

        int count = 0;
        System.out.println("Distinct Triplets Summing to Zero:");

        // Cubic time algorithm O(N^3)
        for (int i = 0; i < N - 2; i++) {
            for (int j = i + 1; j < N - 1; j++) {
                for (int k = j + 1; k < N; k++) {
                    if (a[i] + a[j] + a[k] == 0) {
                        count++;
                        System.out.println(a[i] + " " + a[j] + " " + a[k]);
                    }
                }
            }
        }

        System.out.println("Total Number of Triplets = " + count);
        sc.close();
    }
}
