import java.util.Scanner;

public class SeclargeE {

    void solution (int arr[],int n)
   {
    int Large = arr[0];
    int seclarge=Large;
    for (int i = 0; i < n; i++) {
            if (arr[i] > Large) {
                Large = arr[i];
            }
        }

    for (int i=0;i<arr.length;i++) {
        if((arr[i]>seclarge) && (arr[i]!=Large))
        {
            seclarge=arr[i];
        }
        
    }
    System.out.println("the second largest element is "+seclarge);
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

        SeclargeE obj = new SeclargeE();
        obj.solution(arr, n);
    }
    
}
