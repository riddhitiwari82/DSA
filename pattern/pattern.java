import java.util.Scanner;
class pattern {
    public static void main(String[] args) {
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of  rows");
        int n = sc.nextInt();
        System.out.println("enter no. of  columns");
        int m = sc.nextInt();
        for(i=0;i<n;i++)
        {
            for(j=0;j<m;j++)
            {
                System.out.print("*");
            }
            System.out.println();

        }
    
        sc.close();
    }
    
}
