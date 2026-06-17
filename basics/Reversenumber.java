import java.util.Scanner;


public class Reversenumber {
     void Reverse(int n)
     {
       
        int rev=0;
        while(n>0)
        {
            rev=rev*10+n%10;
            n=n/10;
        }
        System.out.println("reversed number: " + rev);
     }
     public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
    int n = sc.nextInt();
    Reversenumber ob= new Reversenumber();
    ob.Reverse(n);
     }
    
}
