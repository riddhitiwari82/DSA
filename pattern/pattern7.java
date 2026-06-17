import java.util.Scanner;
class pattern7 {
    public static void main(String[] args) {
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of  rows");
        int n = sc.nextInt();
        

        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
           
            for(j=1;j<=2*i-1;j++)
            {
                System.out.print("*");
            }

            System.out.println();

        }
    
        sc.close();
    }
}
    

    

