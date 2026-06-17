import java.util.Scanner;

public class SingleNumber {

    int solution(int arr[],int n)
    {
        for(int i=0;i<n;i++)
        {
            int count=0;
            for(int num=0;num<n;num++)
            {
                if(arr[i]==arr[num])
                {
                    count++;
                    
                }
            }
            if(count==1)
                return arr[i];
           
        }
         return -1;
   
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
           SingleNumber ob= new SingleNumber();
          ob.solution(arr,n);  
          
          System.out.println(ob.solution(arr, n));
        
      }
    
}
