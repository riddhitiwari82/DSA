import java.util.Scanner;
class pattern6 {
    public static void main(String[] args) {
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of  rows");
        int n = sc.nextInt();
        
        for(i=n;i>=0;i--)
        {
            
            for(j=1;j<=i;j++)
            {
                System.out.print( j);
            }
            System.out.println();
           
        }
    
        sc.close();
    }
    
}



