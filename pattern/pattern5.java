import java.util.Scanner;
class pattern5 {
    public static void main(String[] args) {
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of  rows");
        int n = sc.nextInt();
        
        for(i=n;i>=0;i--)
        {
            
            for(j=i;j>=1;j--)
            {
                System.out.print("*");
            }
            System.out.println();
           
        }
    
        sc.close();
    }
    
}

