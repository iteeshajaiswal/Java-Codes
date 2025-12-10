import java.util.Scanner;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;

public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of rows and columns");
        int M = sc.nextInt();
        int N = sc.nextInt();
        int[][] arr = new int[M][N];
        System.out.println("Enter array elements");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));

        pw.println("2D Array Output:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                pw.print(arr[i][j] + " ");
            }
            pw.println();
        }

        pw.flush();
        sc.close();
    }
}
