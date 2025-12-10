import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Aplhabet  : ");
        String s = sc.next();
        s = s.toLowerCase();
        if(s.length()!=1){
            System.out.println("Enter a single character");
        }
        else{
            char c = s.charAt(0);
            if(c=='a'|| c=='e'||c=='i'||c=='o'||c=='u')
                System.out.println("It is a vowel");
            else
                System.out.println("It is a consonent");
        }
    }
}
