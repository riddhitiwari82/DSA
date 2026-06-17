import java.util.Scanner;

class Pattern8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {

            // spaces (increase)
            for(int j = 1; j <= i-1; j++) {
                System.out.print(" ");
            }

            // stars (decrease)
            for(int j = 1; j <= 2*(n-i)+1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}