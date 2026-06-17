import java.util.Scanner;
class pattern2 {
    public static void main(String[] args) {
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of  rows");
        int n = sc.nextInt();
        int a=1;
        for(i=n;i<=n;i++)
        {
            
            for(j=1;j<=i;j++)
            {
                System.out.print(a);
            }
            System.out.println();
            a++;

        }
    
        sc.close();
    }
    
}
