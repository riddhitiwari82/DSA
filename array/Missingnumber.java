import java.util.*;

public class Missingnumber
{
    int solution(int nums[],int n)
    {
        int XOR1=0,XOR2=0;
         int N=n-1;
        for(int i=0;i<N;i++)
        {
           XOR2=XOR2^nums[i];
           XOR1=XOR1^(i+1);
        }
        XOR1=XOR1^n;

        return XOR1^XOR2;
    }
     public static void main(String[]args)
         {
           Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number of elements in the array:");
           int n = sc.nextInt();

          int arr[] = new int[n];

          System.out.println("Enter elements in the array:");
          for (int i = 0; i < n; i++) 
          {
          arr[i] = sc.nextInt();
          }   
          Missingnumber  ob= new Missingnumber();
          ob.solution(arr,n);   
          System.out.println(ob.solution(arr, n));
        
      }
}