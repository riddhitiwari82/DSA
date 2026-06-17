import java.util.Scanner;

class pattern9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of rows");
        int n = sc.nextInt();

        // upper pyramid
        for(int i = 1; i <= n; i++) {

            for(int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            for(int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // lower pyramid (start from 2)
        for(int o = 2; o <= n; o++) {

            for(int l = 1; l <= o-1; l++) {
                System.out.print(" ");
            }

            for(int l = 1; l <= 2*(n-o)+1; l++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}