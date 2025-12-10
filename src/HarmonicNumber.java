import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n !=0){
            float sum = 0;
            for(int i = 1; i <= n; i++){
                sum += (float)1/i;
            }
            System.out.println(sum);
        }
        else{
            System.out.println("Invalid input");
        }
        sc.close();
    }
}
