import java.util.*;
public class Removeduplicated {
     void solution(int arr[],int n){
          int i =0;
             for(int j=1;j<n;j++) 
               {
                   
                    
                    if (arr[i]!=arr[j]){
                         i++;
                         arr[i]=arr[j];
                    }
                    
               } 
              
               for(int k = 0; k <= i; k++) {
               System.out.print(arr[k] + " ");
}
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
           Removeduplicated ob= new Removeduplicated();
          ob.solution(arr,n);   
        
      }

}