

import java.util.Scanner;



public class Palindromenumber {
    void Palindrome(int n)
    {
        int no=n;
        int rev=0;
        while(n>0)
        {
            rev=rev*10+n%10;
            n=n/10;
        }
        if(no==rev)
        {
            System.out.println("the no. is palindrome");
        }
        else
        {
            System.out.println("not a palindrome no.");
        }
    }
    public static void main (String[]args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        Palindromenumber ob= new Palindromenumber();
        ob.Palindrome(n);

    }
    
}
