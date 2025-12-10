import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        String yearN = sc.next();

        if(yearN.length() != 4){
            System.out.println("Invalid Year"); // stop execution to avoid error
        }
        else {
            int year = Integer.parseInt(yearN);

            if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
                System.out.println(year + " is a leap year.");
            } else {
                System.out.println(year + " is not a leap year.");
            }
        }
        sc.close();
    }
}