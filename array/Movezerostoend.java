import java.util.*;

class Movezerostoend
{
    void solution(int arr[],int n)
    {
        int i=0,temp;
        for(int j=0;j<n;j++)
        {
            if(arr[j]!=0)
            {
              temp=arr[i];
              arr[i]=arr[j];
              arr[j]=temp;
              i++;
           
            }  
        }
       for(int k=0;k<n;k++) 
       {
        System.out.println(arr[k]);
       }   

    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements in the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Movezerostoend ob = new Movezerostoend();
        ob.solution(arr, n);
    }
}